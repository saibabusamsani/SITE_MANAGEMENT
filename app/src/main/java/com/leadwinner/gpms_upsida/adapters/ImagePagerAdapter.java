package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.TouchImageView;
import com.squareup.picasso.Picasso;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;

public class ImagePagerAdapter extends PagerAdapter {
    private final ArrayList<String> imageList;
    private final Context context;
    private final int scaleType;
    private final boolean isLocalImage;

    public ImagePagerAdapter(Context context, ArrayList<String> imageList, boolean isLocalImage) {
        this.context = context;
        this.imageList = imageList;
        this.scaleType = 1;
        this.isLocalImage = isLocalImage;

    }

    @NonNull
    @Override
    public Object instantiateItem(ViewGroup container, int position) {
        TouchImageView imageView = new TouchImageView(container.getContext());
        imageView.setAdjustViewBounds(true);
        int SCALE_TYPE_XY = 1;
        if (scaleType == SCALE_TYPE_XY) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        container.addView(imageView, LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT);
        Log.w("ImageAdapter", "image path : " + HttpHelper.IMAGE_URL + imageList.get(position));
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
//byte[] imageBytes = baos.toByteArray();
        String imagePath = imageList.get(position);

        try {
            if (imagePath.length() > 250) {
                // Handle Base64 string
                byte[] imageBytes = Base64.decode(imagePath, Base64.DEFAULT);
                Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                imageView.setImageBitmap(decodedImage);
            } else if (imagePath.startsWith("/") && new File(imagePath).exists()) {
                // Handle local file path
                Bitmap bitmap = BitmapFactory.decodeFile(imagePath);
                imageView.setImageBitmap(bitmap);
            } else if (imagePath.startsWith("http") || imagePath.startsWith("https")) {
                // Handle full URL
                Picasso.get().load(imagePath)
                        .placeholder(R.drawable.ic_loading)
                        .into(imageView);
            } else {
                // Assume server relative path (most common GPMS case)
                Picasso.get().load(HttpHelper.IMAGE_URL + imagePath)
                        .placeholder(R.drawable.ic_loading)
                        .into(imageView);
            }
        }catch (Exception e){
           Log.e(Utils.EXCEPTION,e.toString());
        }

       /* if (context != null && imageList != null) {
            imageView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Fragment fragment = new FullViewFragment();
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("image_list", imageList);
                    FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                    FragmentTransaction transaction = manager.beginTransaction();
                    String backStackName = fragment.getClass().getName();
                    transaction.addToBackStack(backStackName);
                    fragment.setArguments(bundle);
                    transaction.replace(R.id.container, fragment);
                    transaction.commit();
                }
            });
        }*/
        return imageView;
    }

    @Override
    public int getCount() {
        return imageList.size();
    }


    @Override
    public boolean isViewFromObject(View view, Object o) {
        return view == o;
    }


    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {
        container.removeView((ImageView) object);
    }


}
