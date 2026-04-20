package com.leadwinner.gpms_upsida.dao.TypeConvetors;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;

import androidx.room.TypeConverter;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.Images;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCChecklistEntity;

import java.io.ByteArrayOutputStream;
import java.lang.reflect.Type;
import java.util.List;

public class ArrayListToStringTypeConvetor {

    @TypeConverter
    public String getLocation(List<InceptionLocationEntity> strings) {
        if (strings == null) {
            return (null);
        }
        Gson gson = new Gson();
        Type type = new TypeToken<List<InceptionLocationEntity>>() {
        }.getType();
        return gson.toJson(strings, type);
    }

    @TypeConverter
    public List<InceptionLocationEntity> stringToList(String list) {
        if (list == null) {
            return (null);
        }
        Gson gson = new Gson();
        Type type = new TypeToken<List<InceptionLocationEntity>>() {
        }.getType();
        return gson.fromJson(list, type);
    }

    @TypeConverter
    public String getImagesList(List<Images> images) {
        if (images == null) {
            return (null);
        }
        Gson gson = new Gson();
        Type type = new TypeToken<List<Images>>() {
        }.getType();
        return gson.toJson(images, type);
    }

    @TypeConverter
    public List<ImageEntity> getImageString(String image) {
        if (image == null) {
            return (null);
        }
        Gson gson = new Gson();
        Type type = new TypeToken<List<Images>>() {
        }.getType();
        return gson.fromJson(image, type);
    }

    @TypeConverter
    public String getString(List<String> strings) {
        if (strings == null) {
            return (null);
        }
        Gson gson = new Gson();
        Type type = new TypeToken<List<String>>() {
        }.getType();
        return gson.toJson(strings, type);
    }

    @TypeConverter
    public List<String> getList(String string) {
        if (string == null) {
            return (null);
        }
        Gson gson = new Gson();
        Type type = new TypeToken<List<String>>() {
        }.getType();
        return gson.fromJson(string, type);
    }
//    @TypeConverter
//    public static byte[] fromBitmap(Bitmap bitmap)
//    {
//        ByteArrayOutputStream byteArrayOutputStream=new ByteArrayOutputStream();
//        bitmap.compress(Bitmap.CompressFormat.PNG,0,byteArrayOutputStream);
//        return byteArrayOutputStream.toByteArray();
//    }
//    @TypeConverter
//    public static Bitmap toBitmap(byte[] bytes)
//    {
//        return BitmapFactory.decodeByteArray(bytes,0,bytes.length);
//    }
    @TypeConverter
    public static String BitMapToString(Bitmap bitmap){
        ByteArrayOutputStream baos = new  ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG,100, baos);
        byte [] b=baos.toByteArray();
        return Base64.encodeToString(b, Base64.DEFAULT);
    }

    @TypeConverter
    public static Bitmap StringToBitMap(String encodedString){
        try {
            byte[] encodeByte = Base64.decode(encodedString, Base64.DEFAULT);
            return BitmapFactory.decodeByteArray(encodeByte, 0, encodeByte.length);

        } catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
