package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class ThumbnailStreamOpener {
    private static final FileService IsEnabledMessageCompanion = new FileService();
    private final ContentResolver ColorUtils;
    private final List<ImageHeaderParser> ColorUtilsCompanion;
    private final ThumbnailQuery FlutterError;
    private final ArrayPool IsEnabledMessage;
    private final FileService ToggleMessageCompanion;

    ThumbnailStreamOpener(List<ImageHeaderParser> list, ThumbnailQuery thumbnailQuery, ArrayPool arrayPool, ContentResolver contentResolver) {
        this(list, IsEnabledMessageCompanion, thumbnailQuery, arrayPool, contentResolver);
    }

    private ThumbnailStreamOpener(List<ImageHeaderParser> list, FileService fileService, ThumbnailQuery thumbnailQuery, ArrayPool arrayPool, ContentResolver contentResolver) {
        this.ToggleMessageCompanion = fileService;
        this.FlutterError = thumbnailQuery;
        this.IsEnabledMessage = arrayPool;
        this.ColorUtils = contentResolver;
        this.ColorUtilsCompanion = list;
    }

    final int ColorUtilsCompanion(Uri uri) {
        InputStream inputStreamOpenInputStream = null;
        try {
            inputStreamOpenInputStream = this.ColorUtils.openInputStream(uri);
            int iColorUtilsCompanion = ImageHeaderParserUtils.ColorUtilsCompanion(this.ColorUtilsCompanion, inputStreamOpenInputStream, this.IsEnabledMessage);
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused) {
                }
            }
            return iColorUtilsCompanion;
        } catch (IOException | NullPointerException unused2) {
            if (inputStreamOpenInputStream == null) {
                return -1;
            }
            try {
                inputStreamOpenInputStream.close();
                return -1;
            } catch (IOException unused3) {
                return -1;
            }
        } catch (Throwable th) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    public final InputStream IsEnabledMessageCompanion(Uri uri) throws Throwable {
        String strIsEnabledMessage = IsEnabledMessage(uri);
        if (TextUtils.isEmpty(strIsEnabledMessage)) {
            return null;
        }
        File fileIsEnabledMessage = FileService.IsEnabledMessage(strIsEnabledMessage);
        if (!FileService.ColorUtils(fileIsEnabledMessage) || 0 >= FileService.ColorUtilsCompanion(fileIsEnabledMessage)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileIsEnabledMessage);
        try {
            return this.ColorUtils.openInputStream(uriFromFile);
        } catch (NullPointerException e) {
            StringBuilder sb = new StringBuilder("NPE opening uri: ");
            sb.append(uri);
            sb.append(" -> ");
            sb.append(uriFromFile);
            throw ((FileNotFoundException) new FileNotFoundException(sb.toString()).initCause(e));
        }
    }

    private String IsEnabledMessage(Uri uri) throws Throwable {
        Cursor cursorFlutterError;
        Cursor cursor = null;
        try {
            cursorFlutterError = this.FlutterError.FlutterError(uri);
            if (cursorFlutterError != null) {
                try {
                    if (cursorFlutterError.moveToFirst()) {
                        String string = cursorFlutterError.getString(0);
                        if (cursorFlutterError != null) {
                            cursorFlutterError.close();
                        }
                        return string;
                    }
                } catch (SecurityException unused) {
                    if (cursorFlutterError != null) {
                        cursorFlutterError.close();
                    }
                    return null;
                } catch (Throwable th) {
                    cursor = cursorFlutterError;
                    th = th;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorFlutterError != null) {
                cursorFlutterError.close();
            }
            return null;
        } catch (SecurityException unused2) {
            cursorFlutterError = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
