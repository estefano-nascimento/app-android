package androidx.media3.datasource;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class DataSourceBitmapLoader$$ExternalSyntheticLambda0 implements Callable {
    public final /* synthetic */ byte[] ColorUtilsCompanion;
    public final /* synthetic */ DataSourceBitmapLoader FlutterError;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        DataSourceBitmapLoader dataSourceBitmapLoader = this.FlutterError;
        byte[] bArr = this.ColorUtilsCompanion;
        return BitmapUtil.ColorUtils(bArr, bArr.length, dataSourceBitmapLoader.ColorUtils);
    }
}
