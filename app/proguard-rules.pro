# ===============================
# R8 Missing classes suppression
# ===============================
-dontwarn io.micrometer.core.instrument.**
-dontwarn org.apache.logging.log4j.**
-dontwarn org.slf4j.**
-dontwarn reactor.blockhound.**
-dontwarn sun.misc.JavaLangAccess
-dontwarn sun.misc.SharedSecrets
-dontwarn com.fasterxml.jackson.**
-dontwarn com.rometools.rome.**
-dontwarn javax.json.bind.**
-dontwarn javax.mail.**
-dontwarn javax.servlet.**
-dontwarn javax.xml.bind.**
-dontwarn javax.xml.stream.**
-dontwarn javax.xml.transform.stax.**
-dontwarn kotlin.reflect.**
-dontwarn kotlinx.serialization.**

# ===============================
# CRITICAL - Keep Generic Signatures
# (Retrofit needs this to work)
# ===============================
-keepattributes Signature
-keepattributes Exceptions
-keepattributes *Annotation*
-keepattributes EnclosingMethod
-keepattributes InnerClasses

# ===============================
# Your App Classes
# ===============================
-keep class com.leadwinner.gpms_upsida.network.** { *; }
-keep interface com.leadwinner.gpms_upsida.network.** { *; }
-keep class com.leadwinner.gpms_upsida.dao.** { *; }
-keep class com.leadwinner.gpms_upsida.dao.entity.** { *; }
-keep class com.leadwinner.gpms_upsida.models.** { *; }
-keep class com.leadwinner.gpms_upsida.utils.** { *; }
-keep class com.leadwinner.gpms_upsida.fragments.** { *; }

# ===============================
# Retrofit
# ===============================
-keep class retrofit2.** { *; }
-keepclassmembers,allowobfuscation interface * {
    @retrofit2.http.* <methods>;
}
-keepclasseswithmembers class * {
    @retrofit2.* <methods>;
}

# ===============================
# OkHttp
# ===============================
-dontwarn okhttp3.**
-dontwarn okio.**
-keep class okhttp3.** { *; }
-keep interface okhttp3.** { *; }

# ===============================
# Gson
# ===============================
-keep class com.google.gson.** { *; }
-keep class sun.misc.Unsafe { *; }
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
}
-keepclassmembers,allowobfuscation class * {
    @com.google.gson.annotations.SerializedName <fields>;
}

# ===============================
# Firebase
# ===============================
-keep class com.google.firebase.** { *; }
-keep class com.google.android.gms.** { *; }
-dontwarn com.google.firebase.**
-dontwarn com.google.android.gms.**

# ===============================
# Room Database
# ===============================
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-dontwarn androidx.room.paging.**

# ===============================
# Glide
# ===============================
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep class * extends com.bumptech.glide.module.AppGlideModule
-keep public enum com.bumptech.glide.load.ImageHeaderParser$** { *; }