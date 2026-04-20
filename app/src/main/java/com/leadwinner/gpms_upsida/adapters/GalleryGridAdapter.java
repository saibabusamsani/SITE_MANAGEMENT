package com.leadwinner.gpms_upsida.adapters;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.fragments.FullViewFragment;
import com.leadwinner.gpms_upsida.models.AlertFilterDailogUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

public class GalleryGridAdapter extends ArrayAdapter<String> {

    static ViewHolder holder;
    LayoutInflater inflater;
    private Context context;
    private boolean isFromWorkImageGallery;
    private boolean isLocalImage;
    List<String> galleryItems;
    public GalleryGridAdapter(Context context, int resource,
            int textViewResourceId, List<String> galleryItems,boolean isFromWorkImageGallery,boolean isLocalImage) {
        super(context, resource, textViewResourceId, galleryItems);
        inflater = LayoutInflater.from(context);
        this.context = context;
        this.isFromWorkImageGallery = isFromWorkImageGallery;
        this.isLocalImage = isLocalImage;
        this.galleryItems = galleryItems;
    }

    @Override
    public int getCount() {
        return galleryItems.size();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Inflate the views from XML
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.grid_item_layout, parent,
                    false);
            holder = new ViewHolder();
            holder.icon = (ImageView) convertView.findViewById(R.id.image);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        if (isFromWorkImageGallery) {
            Picasso.get().load(HttpHelper.IMAGE_URL + getItem(position))
                    .placeholder(R.drawable.ic_loading)
                    .into(holder.icon);
        }else {
            try {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                byte[] imageBytes = baos.toByteArray();
                if (isLocalImage && getItem(position).length()>250 ) {
                    //todo we have to show image from path also
                    imageBytes = Base64.decode(getItem(position), Base64.DEFAULT);
                    Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                    holder.icon.setImageBitmap(decodedImage);
                }else if (!isLocalImage && getItem(position).length()>250 ) {
                    //todo we have to show image from path also
                    imageBytes = Base64.decode(getItem(position), Base64.DEFAULT);
                    Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                    holder.icon.setImageBitmap(decodedImage);
                }else if (isLocalImage && getItem(position).length()<250 ) {
                    Bitmap ThumbImage = BitmapFactory.decodeFile(getItem(position));
                    holder.icon.setImageBitmap(ThumbImage);
                }  else {
                    Picasso.get().load(HttpHelper.IMAGE_URL + getItem(position))
                            .placeholder(R.drawable.ic_loading)
                            .into(holder.icon);
                }
            }catch (Exception e){
                e.printStackTrace();
            }

            holder.icon.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (!isFromWorkImageGallery){
                        showFullImage(position,galleryItems);
                    }
                }
            });

        }
        return convertView;
    }

    static class ViewHolder {
        public ImageView icon;
    }

    private void showFullImage(int position, List<String> imageList) {
        //    List<String> imageNamesList = new ArrayList<>(itemsImageList.size());
//        Bundle bundle = new Bundle();
//        bundle.putStringArrayList("image_list", (ArrayList<String>) imageList);
//        FragmentTransaction ft = ((FragmentActivity)context).getSupportFragmentManager()
//                .beginTransaction();
//        Fragment fragment = new FullViewFragment();
//        bundle.putBoolean("is_single image_view", false);
//        bundle.putInt("position", position);
//        bundle.putBoolean("is_local_image", true);
//        fragment.setArguments(bundle);
//        ft.replace(R.id.container, fragment);
//        ft.addToBackStack(null);
//        ft.commit();
        AlertFilterDailogUtils.getAlertDialogForImageView(context,true,position,imageList);


    }

}
