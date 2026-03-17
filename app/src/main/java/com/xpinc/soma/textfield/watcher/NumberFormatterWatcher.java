package com.xpinc.soma.textfield.watcher;

import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u000bJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0011J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\b\r\u0010\u0011J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\b\t\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\r\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\r\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0014\u0010\t\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0014\u0010\u000f\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001a"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/NumberFormatterWatcher;", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler;", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "p0", "", "p1", "<init>", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;I)V", "", "FlutterError", "()V", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "", "ColorUtils", "(Ljava/lang/String;Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "IsEnabledMessageCompanion", "", "(D)V", "IsEnabledMessage", "(Ljava/lang/String;)D", "ColorUtilsCompanion", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "Ljava/util/Locale;", "Ljava/util/Locale;", "Ljava/text/NumberFormat;", "Ljava/text/NumberFormat;", "D"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class NumberFormatterWatcher implements WatcherHandler {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final double IsEnabledMessageCompanion;
    public final SomaCurrencyEditText ColorUtilsCompanion;
    private final NumberFormat FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Locale ColorUtils;

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtilsCompanion() {
        WatcherHandler.DefaultImpls.IsEnabledMessage();
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final long getWakelockPlusApiCodec() {
        return WatcherHandler.DefaultImpls.IsEnabledMessageCompanion();
    }

    public NumberFormatterWatcher(SomaCurrencyEditText somaCurrencyEditText, int i) {
        Intrinsics.checkNotNullParameter(somaCurrencyEditText, "");
        this.ColorUtilsCompanion = somaCurrencyEditText;
        this.ColorUtils = new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR");
        this.IsEnabledMessageCompanion = Math.pow(10.0d, i);
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(this.ColorUtils);
        this.FlutterError = currencyInstance;
        currencyInstance.setMinimumFractionDigits(i);
    }

    protected final void FlutterError() {
        NumberFormat numberFormat = this.FlutterError;
        Intrinsics.checkNotNull(numberFormat, "");
        DecimalFormatSymbols decimalFormatSymbols = ((DecimalFormat) numberFormat).getDecimalFormatSymbols();
        decimalFormatSymbols.setCurrencySymbol("");
        ((DecimalFormat) this.FlutterError).setDecimalFormatSymbols(decimalFormatSymbols);
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void IsEnabledMessageCompanion(SomaCurrencyEditText p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        String str = this.FlutterError.format(ColorUtils(String.valueOf(p0.getText())));
        Intrinsics.checkNotNullExpressionValue(str, "");
        p0.setText(str);
        p0.setSelection(String.valueOf(p0.getText()).length());
    }

    public final void IsEnabledMessageCompanion(double p0) {
        String str = this.FlutterError.format(ColorUtils(String.valueOf(this.ColorUtilsCompanion.getText())) + p0);
        Intrinsics.checkNotNullExpressionValue(str, "");
        this.ColorUtilsCompanion.setText(str);
        SomaCurrencyEditText somaCurrencyEditText = this.ColorUtilsCompanion;
        somaCurrencyEditText.setSelection(String.valueOf(somaCurrencyEditText.getText()).length());
    }

    public final void ColorUtils(double p0) {
        double dColorUtils = ColorUtils(String.valueOf(this.ColorUtilsCompanion.getText())) - p0;
        String str = this.FlutterError.format(dColorUtils < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : Double.valueOf(dColorUtils));
        Intrinsics.checkNotNullExpressionValue(str, "");
        this.ColorUtilsCompanion.setText(str);
        SomaCurrencyEditText somaCurrencyEditText = this.ColorUtilsCompanion;
        somaCurrencyEditText.setSelection(String.valueOf(somaCurrencyEditText.getText()).length());
    }

    public final void FlutterError(double p0) {
        String str = this.FlutterError.format(ColorUtils(String.valueOf(this.ColorUtilsCompanion.getText())) / p0);
        Intrinsics.checkNotNullExpressionValue(str, "");
        this.ColorUtilsCompanion.setText(str);
        SomaCurrencyEditText somaCurrencyEditText = this.ColorUtilsCompanion;
        somaCurrencyEditText.setSelection(String.valueOf(somaCurrencyEditText.getText()).length());
    }

    public final void IsEnabledMessage(double p0) {
        String str = this.FlutterError.format(p0 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : Double.valueOf(p0));
        Intrinsics.checkNotNullExpressionValue(str, "");
        this.ColorUtilsCompanion.setText(str);
        SomaCurrencyEditText somaCurrencyEditText = this.ColorUtilsCompanion;
        somaCurrencyEditText.setSelection(String.valueOf(somaCurrencyEditText.getText()).length());
    }

    public final double ColorUtils(String p0) {
        String strReplace = new Regex("[^\\d]").replace(p0, "");
        return strReplace.length() > 0 ? Double.parseDouble(strReplace) / this.IsEnabledMessageCompanion : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final /* bridge */ /* synthetic */ WatcherHandler.Priority IsEnabledMessage() {
        return WatcherHandler.Priority.HIGH.INSTANCE;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtils(String p0, SomaCurrencyEditText p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void FlutterError(SomaCurrencyEditText p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }
}
