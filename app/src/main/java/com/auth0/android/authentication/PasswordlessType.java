package com.auth0.android.authentication;

/* JADX INFO: loaded from: classes9.dex */
public enum PasswordlessType {
    WEB_LINK,
    ANDROID_LINK,
    CODE;

    /* JADX INFO: renamed from: com.auth0.android.authentication.PasswordlessType$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] FlutterError;

        static {
            int[] iArr = new int[PasswordlessType.values().length];
            FlutterError = iArr;
            try {
                iArr[PasswordlessType.CODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[PasswordlessType.WEB_LINK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                FlutterError[PasswordlessType.ANDROID_LINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
