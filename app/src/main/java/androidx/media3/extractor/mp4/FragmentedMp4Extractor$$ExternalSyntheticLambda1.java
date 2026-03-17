package androidx.media3.extractor.mp4;

import android.net.Uri;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.text.SubtitleParser;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class FragmentedMp4Extractor$$ExternalSyntheticLambda1 implements ExtractorsFactory {
    public final /* synthetic */ SubtitleParser.Factory ColorUtils;

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final /* synthetic */ ExtractorsFactory ColorUtils(SubtitleParser.Factory factory) {
        return ExtractorsFactory.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final /* synthetic */ ExtractorsFactory FlutterError(boolean z) {
        return ExtractorsFactory.CC.ColorUtils(this);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] FlutterError(Uri uri, Map map) {
        return ExtractorsFactory.CC.IsEnabledMessageCompanion(this);
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final Extractor[] ColorUtils() {
        return FragmentedMp4Extractor.ColorUtilsCompanion(this.ColorUtils);
    }
}
