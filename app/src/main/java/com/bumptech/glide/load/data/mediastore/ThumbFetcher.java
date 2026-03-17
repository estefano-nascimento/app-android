package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.ExifOrientationStream;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThumbFetcher implements DataFetcher<InputStream> {
    private final ThumbnailStreamOpener ColorUtils;
    private InputStream FlutterError;
    private final Uri IsEnabledMessage;

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    public static ThumbFetcher FlutterError(Context context, Uri uri) {
        return FlutterError(context, uri, new ImageThumbnailQuery(context.getContentResolver()));
    }

    public static ThumbFetcher ColorUtilsCompanion(Context context, Uri uri) {
        return FlutterError(context, uri, new VideoThumbnailQuery(context.getContentResolver()));
    }

    private static ThumbFetcher FlutterError(Context context, Uri uri, ThumbnailQuery thumbnailQuery) {
        ArrayPool arrayPool = Glide.IsEnabledMessageCompanion(context).IsEnabledMessage;
        List<ImageHeaderParser> listIsEnabledMessageCompanion = Glide.IsEnabledMessageCompanion(context).Messages_gKt.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        if (!listIsEnabledMessageCompanion.isEmpty()) {
            return new ThumbFetcher(uri, new ThumbnailStreamOpener(listIsEnabledMessageCompanion, thumbnailQuery, arrayPool, context.getContentResolver()));
        }
        throw new Registry.NoImageHeaderParserException();
    }

    private ThumbFetcher(Uri uri, ThumbnailStreamOpener thumbnailStreamOpener) {
        this.IsEnabledMessage = uri;
        this.ColorUtils = thumbnailStreamOpener;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void loadData(Priority priority, DataFetcher.DataCallback<? super InputStream> dataCallback) throws Throwable {
        try {
            InputStream inputStreamIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(this.IsEnabledMessage);
            int iColorUtilsCompanion = inputStreamIsEnabledMessageCompanion != null ? this.ColorUtils.ColorUtilsCompanion(this.IsEnabledMessage) : -1;
            if (iColorUtilsCompanion != -1) {
                inputStreamIsEnabledMessageCompanion = new ExifOrientationStream(inputStreamIsEnabledMessageCompanion, iColorUtilsCompanion);
            }
            this.FlutterError = inputStreamIsEnabledMessageCompanion;
            dataCallback.onDataReady(inputStreamIsEnabledMessageCompanion);
        } catch (FileNotFoundException e) {
            dataCallback.onLoadFailed(e);
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cleanup() {
        InputStream inputStream = this.FlutterError;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    static class VideoThumbnailQuery implements ThumbnailQuery {
        private static final String[] ColorUtilsCompanion = {"_data"};
        private final ContentResolver IsEnabledMessageCompanion;

        VideoThumbnailQuery(ContentResolver contentResolver) {
            this.IsEnabledMessageCompanion = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.mediastore.ThumbnailQuery
        public final Cursor FlutterError(Uri uri) {
            return this.IsEnabledMessageCompanion.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, ColorUtilsCompanion, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    static class ImageThumbnailQuery implements ThumbnailQuery {
        private static final String[] IsEnabledMessageCompanion = {"_data"};
        private final ContentResolver ColorUtils;

        ImageThumbnailQuery(ContentResolver contentResolver) {
            this.ColorUtils = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.mediastore.ThumbnailQuery
        public final Cursor FlutterError(Uri uri) {
            return this.ColorUtils.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, IsEnabledMessageCompanion, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }
}
