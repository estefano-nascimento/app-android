package com.squareup.picasso;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes5.dex */
public interface Cache {
    public static final Cache IsEnabledMessageCompanion = new Cache() { // from class: com.squareup.picasso.Cache.1
        @Override // com.squareup.picasso.Cache
        public final int FlutterError() {
            return 0;
        }

        @Override // com.squareup.picasso.Cache
        public final Bitmap IsEnabledMessage(String str) {
            return null;
        }

        @Override // com.squareup.picasso.Cache
        public final void IsEnabledMessage(String str, Bitmap bitmap) {
        }

        @Override // com.squareup.picasso.Cache
        public final int IsEnabledMessageCompanion() {
            return 0;
        }
    };

    int FlutterError();

    Bitmap IsEnabledMessage(String str);

    void IsEnabledMessage(String str, Bitmap bitmap);

    int IsEnabledMessageCompanion();
}
