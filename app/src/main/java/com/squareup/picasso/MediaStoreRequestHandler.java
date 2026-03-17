package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestHandler;
import io.ktor.http.LinkHeader;
import java.io.IOException;
import okio.Okio;

/* JADX INFO: loaded from: classes5.dex */
class MediaStoreRequestHandler extends ContentStreamRequestHandler {
    private static final String[] FlutterError = {"orientation"};

    MediaStoreRequestHandler(Context context) {
        super(context);
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    public final boolean ColorUtilsCompanion(Request request) {
        Uri uri = request.ICustomTabsCallbackDefault;
        return "content".equals(uri.getScheme()) && LinkHeader.Parameters.Media.equals(uri.getAuthority());
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    public final RequestHandler.Result IsEnabledMessageCompanion(Request request, int i) throws IOException {
        PicassoKind picassoKind;
        Bitmap thumbnail;
        ContentResolver contentResolver = this.IsEnabledMessage.getContentResolver();
        int iIsEnabledMessage = IsEnabledMessage(contentResolver, request.ICustomTabsCallbackDefault);
        String type = contentResolver.getType(request.ICustomTabsCallbackDefault);
        boolean z = type != null && type.startsWith("video/");
        if (request.ICustomTabsCallback != 0 || request._BOUNDARY != 0) {
            int i2 = request.ICustomTabsCallback;
            int i3 = request._BOUNDARY;
            if (i2 <= PicassoKind.MICRO.WakelockPlusApi && i3 <= PicassoKind.MICRO.FlutterError) {
                picassoKind = PicassoKind.MICRO;
            } else if (i2 <= PicassoKind.MINI.WakelockPlusApi && i3 <= PicassoKind.MINI.FlutterError) {
                picassoKind = PicassoKind.MINI;
            } else {
                picassoKind = PicassoKind.FULL;
            }
            PicassoKind picassoKind2 = picassoKind;
            if (!z && picassoKind2 == PicassoKind.FULL) {
                return new RequestHandler.Result(null, Okio.FlutterError(this.IsEnabledMessage.getContentResolver().openInputStream(request.ICustomTabsCallbackDefault)), Picasso.LoadedFrom.DISK, iIsEnabledMessage);
            }
            long id = ContentUris.parseId(request.ICustomTabsCallbackDefault);
            BitmapFactory.Options optionsFlutterError = FlutterError(request);
            optionsFlutterError.inJustDecodeBounds = true;
            ColorUtilsCompanion(request.ICustomTabsCallback, request._BOUNDARY, picassoKind2.WakelockPlusApi, picassoKind2.FlutterError, optionsFlutterError, request);
            if (z) {
                thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, id, picassoKind2 == PicassoKind.FULL ? 1 : picassoKind2.ColorUtils, optionsFlutterError);
            } else {
                thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, id, picassoKind2.ColorUtils, optionsFlutterError);
            }
            if (thumbnail != null) {
                return new RequestHandler.Result(thumbnail, null, Picasso.LoadedFrom.DISK, iIsEnabledMessage);
            }
        }
        return new RequestHandler.Result(null, Okio.FlutterError(this.IsEnabledMessage.getContentResolver().openInputStream(request.ICustomTabsCallbackDefault)), Picasso.LoadedFrom.DISK, iIsEnabledMessage);
    }

    private static int IsEnabledMessage(ContentResolver contentResolver, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, FlutterError, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                int i = cursorQuery.getInt(0);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return i;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (RuntimeException unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    enum PicassoKind {
        MICRO(3, 96, 96),
        MINI(1, 512, 384),
        FULL(2, -1, -1);

        final int ColorUtils;
        final int FlutterError;
        final int WakelockPlusApi;

        PicassoKind(int i, int i2, int i3) {
            this.ColorUtils = i;
            this.WakelockPlusApi = i2;
            this.FlutterError = i3;
        }
    }
}
