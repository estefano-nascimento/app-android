package androidx.media3.datasource;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.media3.common.util.BitmapLoader;
import androidx.media3.datasource.DataSource;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.io.IOException;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes6.dex */
public final class DataSourceBitmapLoader implements BitmapLoader {
    public static final Supplier<ListeningExecutorService> IsEnabledMessageCompanion = Suppliers.memoize(new Supplier() { // from class: androidx.media3.datasource.DataSourceBitmapLoader$$ExternalSyntheticLambda1
        @Override // com.google.common.base.Supplier
        public final Object get() {
            return MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor());
        }
    });
    final BitmapFactory.Options ColorUtils;
    final DataSource.Factory FlutterError;

    static Bitmap IsEnabledMessageCompanion(DataSource dataSource, Uri uri, BitmapFactory.Options options) throws IOException {
        try {
            dataSource.ColorUtilsCompanion(new DataSpec(uri));
            byte[] bArrIsEnabledMessage = DataSourceUtil.IsEnabledMessage(dataSource);
            return BitmapUtil.ColorUtils(bArrIsEnabledMessage, bArrIsEnabledMessage.length, options);
        } finally {
            dataSource.ColorUtilsCompanion();
        }
    }
}
