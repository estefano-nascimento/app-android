package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.DataReader;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface DataSource extends DataReader {

    public interface Factory {
        DataSource IsEnabledMessage();
    }

    Map<String, List<String>> ColorUtils();

    void ColorUtils(TransferListener transferListener);

    long ColorUtilsCompanion(DataSpec dataSpec) throws IOException;

    void ColorUtilsCompanion() throws IOException;

    Uri IsEnabledMessageCompanion();

    /* JADX INFO: renamed from: androidx.media3.datasource.DataSource$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Map ColorUtils() {
            return Collections.emptyMap();
        }
    }
}
