#include <jni.h>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_pspproject_android_MainActivity_nativeGetStatus(JNIEnv* env, jobject /* thiz */) {
    constexpr char status[] =
        "Native ARM64 bridge is working. PSP CPU, HLE, graphics and audio are not integrated yet.";
    return env->NewStringUTF(status);
}
