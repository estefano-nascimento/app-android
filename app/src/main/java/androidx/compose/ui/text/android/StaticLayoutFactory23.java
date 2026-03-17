package androidx.compose.ui.text.android;

import android.os.Build;
import android.text.StaticLayout;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/text/android/StaticLayoutFactory23;", "Landroidx/compose/ui/text/android/StaticLayoutFactoryImpl;", "<init>", "()V", "Landroidx/compose/ui/text/android/StaticLayoutParams;", "p0", "Landroid/text/StaticLayout;", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/android/StaticLayoutParams;)Landroid/text/StaticLayout;", "", "p1", "IsEnabledMessage", "(Landroid/text/StaticLayout;Z)Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class StaticLayoutFactory23 implements StaticLayoutFactoryImpl {
    @Override // androidx.compose.ui.text.android.StaticLayoutFactoryImpl
    public final StaticLayout ColorUtilsCompanion(StaticLayoutParams p0) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(p0.getICustomTabsCallback(), p0.getICustomTabsCallbackDefault(), p0.getColorUtils(), p0.getWakelockPlusApiCompanionExternalSyntheticLambda1(), p0.getICustomTabsCallback_Parcel());
        builderObtain.setTextDirection(p0.get_CREATION());
        builderObtain.setAlignment(p0.getIsEnabledMessage());
        builderObtain.setMaxLines(p0.getWakelockPlusApiCompanionExternalSyntheticLambda0());
        builderObtain.setEllipsize(p0.getFlutterError());
        builderObtain.setEllipsizedWidth(p0.getIsEnabledMessageCompanion());
        builderObtain.setLineSpacing(p0.getArtificialStackFrames(), p0.getWakelockPlusApiCodec());
        builderObtain.setIncludePad(p0.getWakelockPlusApiCompanion());
        builderObtain.setBreakStrategy(p0.getColorUtilsCompanion());
        builderObtain.setHyphenationFrequency(p0.getToggleMessageCompanion());
        builderObtain.setIndents(p0.getToggleMessage(), p0.getCoroutineDebuggingKt());
        if (Build.VERSION.SDK_INT >= 26) {
            StaticLayoutFactory26.IsEnabledMessage(builderObtain, p0.getMessages_gKt());
        }
        if (Build.VERSION.SDK_INT >= 28) {
            StaticLayoutFactory28.IsEnabledMessageCompanion(builderObtain, p0.get_BOUNDARY());
        }
        if (Build.VERSION.SDK_INT >= 33) {
            StaticLayoutFactory33.IsEnabledMessageCompanion(builderObtain, p0.getWakelockPlusApi(), p0.getWakelockPlusApiCompanioncodec2());
        }
        return builderObtain.build();
    }

    @Override // androidx.compose.ui.text.android.StaticLayoutFactoryImpl
    public final boolean IsEnabledMessage(StaticLayout p0, boolean p1) {
        if (Build.VERSION.SDK_INT >= 33) {
            return StaticLayoutFactory33.ColorUtilsCompanion(p0);
        }
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return p1;
    }
}
