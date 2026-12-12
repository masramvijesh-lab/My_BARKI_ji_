# Keep OkHttp and Kotlin coroutine metadata intact if minification is enabled later
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod
-dontwarn okhttp3.**
  
