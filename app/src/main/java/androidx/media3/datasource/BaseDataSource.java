package androidx.media3.datasource;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseDataSource implements DataSource {
    private int ColorUtilsCompanion;
    private final boolean FlutterError;
    private DataSpec IsEnabledMessage;
    private final ArrayList<TransferListener> IsEnabledMessageCompanion = new ArrayList<>(1);

    public BaseDataSource(boolean z) {
        this.FlutterError = z;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtils(TransferListener transferListener) {
        Assertions.FlutterError(transferListener);
        if (this.IsEnabledMessageCompanion.contains(transferListener)) {
            return;
        }
        this.IsEnabledMessageCompanion.add(transferListener);
        this.ColorUtilsCompanion++;
    }

    protected final void FlutterError(DataSpec dataSpec) {
        for (int i = 0; i < this.ColorUtilsCompanion; i++) {
            this.IsEnabledMessageCompanion.get(i).ColorUtilsCompanion(dataSpec, this.FlutterError);
        }
    }

    protected final void ColorUtils(DataSpec dataSpec) {
        this.IsEnabledMessage = dataSpec;
        for (int i = 0; i < this.ColorUtilsCompanion; i++) {
            this.IsEnabledMessageCompanion.get(i).ColorUtils(dataSpec, this.FlutterError);
        }
    }

    protected final void ColorUtilsCompanion(int i) {
        DataSpec dataSpec = (DataSpec) Util.ColorUtilsCompanion(this.IsEnabledMessage);
        for (int i2 = 0; i2 < this.ColorUtilsCompanion; i2++) {
            this.IsEnabledMessageCompanion.get(i2).ColorUtilsCompanion(dataSpec, this.FlutterError, i);
        }
    }

    protected final void B_() {
        DataSpec dataSpec = (DataSpec) Util.ColorUtilsCompanion(this.IsEnabledMessage);
        for (int i = 0; i < this.ColorUtilsCompanion; i++) {
            this.IsEnabledMessageCompanion.get(i).FlutterError(dataSpec, this.FlutterError);
        }
        this.IsEnabledMessage = null;
    }

    @Override // androidx.media3.datasource.DataSource
    public /* synthetic */ Map ColorUtils() {
        return DataSource.CC.ColorUtils();
    }
}
