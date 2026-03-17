package br.com.xpinc.stock.widget.card;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.CardServiceDetailBinding;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b[\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R.\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\u0019\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R.\u0010\u001c\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R.\u0010\u001f\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R.\u0010\"\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R.\u0010%\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0014\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010\u0018R.\u0010(\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0014\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R.\u0010+\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0014\u001a\u0004\b,\u0010\u0016\"\u0004\b-\u0010\u0018R.\u0010.\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0014\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R.\u00101\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0014\u001a\u0004\b2\u0010\u0016\"\u0004\b3\u0010\u0018R.\u00104\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0014\u001a\u0004\b5\u0010\u0016\"\u0004\b6\u0010\u0018R.\u00107\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0014\u001a\u0004\b8\u0010\u0016\"\u0004\b9\u0010\u0018R.\u0010:\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0014\u001a\u0004\b;\u0010\u0016\"\u0004\b<\u0010\u0018R.\u0010=\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010\u0014\u001a\u0004\b>\u0010\u0016\"\u0004\b?\u0010\u0018R.\u0010@\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010\u0014\u001a\u0004\bA\u0010\u0016\"\u0004\bB\u0010\u0018R.\u0010C\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0014\u001a\u0004\bD\u0010\u0016\"\u0004\bE\u0010\u0018R.\u0010F\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0014\u001a\u0004\bG\u0010\u0016\"\u0004\bH\u0010\u0018R.\u0010I\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010\u0014\u001a\u0004\bJ\u0010\u0016\"\u0004\bK\u0010\u0018R.\u0010L\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010\u0014\u001a\u0004\bM\u0010\u0016\"\u0004\bN\u0010\u0018R.\u0010O\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010\u0014\u001a\u0004\bP\u0010\u0016\"\u0004\bQ\u0010\u0018R.\u0010R\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010\u0014\u001a\u0004\bS\u0010\u0016\"\u0004\bT\u0010\u0018R.\u0010U\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010\u0014\u001a\u0004\bV\u0010\u0016\"\u0004\bW\u0010\u0018R.\u0010X\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010\u0014\u001a\u0004\bY\u0010\u0016\"\u0004\bZ\u0010\u0018R.\u0010[\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010\u0014\u001a\u0004\b\\\u0010\u0016\"\u0004\b]\u0010\u0018R.\u0010^\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010\u0014\u001a\u0004\b_\u0010\u0016\"\u0004\b`\u0010\u0018R.\u0010a\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010\u0014\u001a\u0004\bb\u0010\u0016\"\u0004\bc\u0010\u0018R.\u0010d\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010\u0014\u001a\u0004\be\u0010\u0016\"\u0004\bf\u0010\u0018R.\u0010g\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bg\u0010\u0014\u001a\u0004\bh\u0010\u0016\"\u0004\bi\u0010\u0018R.\u0010j\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bj\u0010\u0014\u001a\u0004\bk\u0010\u0016\"\u0004\bl\u0010\u0018R.\u0010n\u001a\u0004\u0018\u00010m2\b\u0010\u0012\u001a\u0004\u0018\u00010m8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR.\u0010t\u001a\u0004\u0018\u00010m2\b\u0010\u0012\u001a\u0004\u0018\u00010m8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bt\u0010o\u001a\u0004\bu\u0010q\"\u0004\bv\u0010sR.\u0010w\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bw\u0010\u0014\u001a\u0004\bx\u0010\u0016\"\u0004\by\u0010\u0018R<\u0010|\u001a\n\u0012\u0004\u0012\u00020{\u0018\u00010z2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020{\u0018\u00010z8\u0007@GX\u0087\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R2\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010\u0014\u001a\u0005\b\u0083\u0001\u0010\u0016\"\u0005\b\u0084\u0001\u0010\u0018R?\u0010\u0085\u0001\u001a\n\u0012\u0004\u0012\u00020{\u0018\u00010z2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020{\u0018\u00010z8\u0007@GX\u0087\u000e¢\u0006\u0016\n\u0005\b\u0085\u0001\u0010}\u001a\u0005\b\u0086\u0001\u0010\u007f\"\u0006\b\u0087\u0001\u0010\u0081\u0001R2\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010\u0014\u001a\u0005\b\u0089\u0001\u0010\u0016\"\u0005\b\u008a\u0001\u0010\u0018R?\u0010\u008b\u0001\u001a\n\u0012\u0004\u0012\u00020{\u0018\u00010z2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020{\u0018\u00010z8\u0007@GX\u0087\u000e¢\u0006\u0016\n\u0005\b\u008b\u0001\u0010}\u001a\u0005\b\u008c\u0001\u0010\u007f\"\u0006\b\u008d\u0001\u0010\u0081\u0001"}, d2 = {"Lbr/com/xpinc/stock/widget/card/ServiceDetailCard;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/stock/widget/databinding/CardServiceDetailBinding;", "binding", "Lbr/com/xpinc/stock/widget/databinding/CardServiceDetailBinding;", "getBinding", "()Lbr/com/xpinc/stock/widget/databinding/CardServiceDetailBinding;", "setBinding", "(Lbr/com/xpinc/stock/widget/databinding/CardServiceDetailBinding;)V", "", "value", "date", "Ljava/lang/String;", "getDate", "()Ljava/lang/String;", "setDate", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "subtitle", "getSubtitle", "setSubtitle", "titleText1", "getTitleText1", "setTitleText1", "infoText1", "getInfoText1", "setInfoText1", "titleText2", "getTitleText2", "setTitleText2", "infoText2", "getInfoText2", "setInfoText2", "titleText3", "getTitleText3", "setTitleText3", "infoText3", "getInfoText3", "setInfoText3", "titleText4", "getTitleText4", "setTitleText4", "infoText4", "getInfoText4", "setInfoText4", "titleText5", "getTitleText5", "setTitleText5", "infoText5", "getInfoText5", "setInfoText5", "titleText6", "getTitleText6", "setTitleText6", "infoText6", "getInfoText6", "setInfoText6", "titleText7", "getTitleText7", "setTitleText7", "infoText7", "getInfoText7", "setInfoText7", "titleText8", "getTitleText8", "setTitleText8", "infoText8", "getInfoText8", "setInfoText8", "titleText9", "getTitleText9", "setTitleText9", "infoText9", "getInfoText9", "setInfoText9", "titleText10", "getTitleText10", "setTitleText10", "infoText10", "getInfoText10", "setInfoText10", "titleText11", "getTitleText11", "setTitleText11", "infoText11", "getInfoText11", "setInfoText11", "titleText12", "getTitleText12", "setTitleText12", "infoText12", "getInfoText12", "setInfoText12", "titleText13", "getTitleText13", "setTitleText13", "infoText13", "getInfoText13", "setInfoText13", "", "showLayoutButton", "Ljava/lang/Boolean;", "getShowLayoutButton", "()Ljava/lang/Boolean;", "setShowLayoutButton", "(Ljava/lang/Boolean;)V", "dynamicSpace", "getDynamicSpace", "setDynamicSpace", "primaryButtonText", "getPrimaryButtonText", "setPrimaryButtonText", "Lkotlin/Function0;", "", "primaryButtonCallBack", "Lkotlin/jvm/functions/Function0;", "getPrimaryButtonCallBack", "()Lkotlin/jvm/functions/Function0;", "setPrimaryButtonCallBack", "(Lkotlin/jvm/functions/Function0;)V", "secondaryButtonText", "getSecondaryButtonText", "setSecondaryButtonText", "secondaryButtonCallBack", "getSecondaryButtonCallBack", "setSecondaryButtonCallBack", "linkText", "getLinkText", "setLinkText", "linkTextCallBack", "getLinkTextCallBack", "setLinkTextCallBack"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServiceDetailCard extends LinearLayoutCompat {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private CardServiceDetailBinding binding;
    private String date;
    private Boolean dynamicSpace;
    private String infoText1;
    private String infoText10;
    private String infoText11;
    private String infoText12;
    private String infoText13;
    private String infoText2;
    private String infoText3;
    private String infoText4;
    private String infoText5;
    private String infoText6;
    private String infoText7;
    private String infoText8;
    private String infoText9;
    private String linkText;
    private Function0<Unit> linkTextCallBack;
    private Function0<Unit> primaryButtonCallBack;
    private String primaryButtonText;
    private Function0<Unit> secondaryButtonCallBack;
    private String secondaryButtonText;
    private Boolean showLayoutButton;
    private String subtitle;
    private String title;
    private String titleText1;
    private String titleText10;
    private String titleText11;
    private String titleText12;
    private String titleText13;
    private String titleText2;
    private String titleText3;
    private String titleText4;
    private String titleText5;
    private String titleText6;
    private String titleText7;
    private String titleText8;
    private String titleText9;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ServiceDetailCard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        attributeSet = (i2 & 2) != 0 ? null : attributeSet;
        if ((i2 & 4) != 0) {
            int i3 = ColorUtilsCompanion + 93;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                i = R.attr.WakelockPlusApi;
                int i4 = 2 / 0;
            } else {
                i = R.attr.WakelockPlusApi;
            }
            int i5 = FlutterError + 97;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceDetailCard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.date = "";
        this.title = "";
        this.subtitle = "";
        this.titleText1 = "";
        this.infoText1 = "";
        this.titleText2 = "";
        this.infoText2 = "";
        this.titleText3 = "";
        this.infoText3 = "";
        this.titleText4 = "";
        this.infoText4 = "";
        this.titleText5 = "";
        this.infoText5 = "";
        this.titleText6 = "";
        this.infoText6 = "";
        this.titleText7 = "";
        this.infoText7 = "";
        this.titleText8 = "";
        this.infoText8 = "";
        this.titleText9 = "";
        this.infoText9 = "";
        this.titleText10 = "";
        this.infoText10 = "";
        this.titleText11 = "";
        this.infoText11 = "";
        this.titleText12 = "";
        this.infoText12 = "";
        this.titleText13 = "";
        this.infoText13 = "";
        Boolean bool = Boolean.FALSE;
        this.showLayoutButton = bool;
        this.dynamicSpace = bool;
        this.primaryButtonText = "";
        this.secondaryButtonText = "";
        this.linkText = "";
        this.binding = CardServiceDetailBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
    }

    public final void setDate(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.date = str;
            throw null;
        }
        this.date = str;
        String str2 = str;
        if (str2 != null) {
            int i4 = i3 + 43;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (!StringsKt.isBlank(str2)) {
                SomaTextView somaTextView = this.binding.FlutterError;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.FlutterError.setText(this.date);
                return;
            }
        }
        SomaTextView somaTextView2 = this.binding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
        int i6 = ColorUtilsCompanion + 59;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            this.title = str;
            throw null;
        }
        this.title = str;
        if (str != null) {
            int i4 = i3 + 107;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (!StringsKt.isBlank(r11)) {
                int i6 = ColorUtilsCompanion + 65;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    SomaTextView somaTextView = this.binding.ICustomTabsCallback_Parcel;
                    Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                    ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                    this.binding.ICustomTabsCallback_Parcel.setText(this.title);
                    return;
                }
                SomaTextView somaTextView2 = this.binding.ICustomTabsCallback_Parcel;
                Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.ICustomTabsCallback_Parcel.setText(this.title);
                int i7 = 90 / 0;
                return;
            }
        }
        SomaTextView somaTextView3 = this.binding.ICustomTabsCallback_Parcel;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.FlutterError(somaTextView3);
    }

    public final void setSubtitle(String str) {
        int i = 2 % 2;
        this.subtitle = str;
        String str2 = str;
        if (str2 != null) {
            int i2 = ColorUtilsCompanion + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            if (!StringsKt.isBlank(str2)) {
                SomaTextView somaTextView = this.binding.ICustomTabsCallbackStub;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.ICustomTabsCallbackStub.setText(this.subtitle);
                int i4 = FlutterError + 109;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return;
            }
        }
        SomaTextView somaTextView2 = this.binding.ICustomTabsCallbackStub;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
    }

    public final void setTitleText1(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.titleText1 = str;
        String str2 = str;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.ICustomTabsServiceDefault;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.binding.ICustomTabsServiceDefault.setText(this.titleText1);
            return;
        }
        SomaTextView somaTextView2 = this.binding.ICustomTabsServiceDefault;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
        int i4 = ColorUtilsCompanion + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setInfoText1(String str) {
        int i = 2 % 2;
        this.infoText1 = str;
        String str2 = str;
        if (str2 != null) {
            int i2 = ColorUtilsCompanion + 13;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            if (!StringsKt.isBlank(str2)) {
                SomaTextView somaTextView = this.binding.ColorUtils;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.ColorUtils.setText(this.infoText1);
                return;
            }
        }
        SomaTextView somaTextView2 = this.binding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
        int i4 = FlutterError + 77;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 86 / 0;
        }
    }

    public final void setTitleText2(String str) {
        int i = 2 % 2;
        this.titleText2 = str;
        String str2 = str;
        if (str2 != null) {
            int i2 = FlutterError + 7;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                StringsKt.isBlank(str2);
                obj.hashCode();
                throw null;
            }
            if (!StringsKt.isBlank(str2)) {
                int i3 = ColorUtilsCompanion + 45;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    SomaTextView somaTextView = this.binding.ICustomTabsServiceStub;
                    Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                    ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                    this.binding.ICustomTabsServiceStub.setText(this.titleText2);
                    return;
                }
                SomaTextView somaTextView2 = this.binding.ICustomTabsServiceStub;
                Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.ICustomTabsServiceStub.setText(this.titleText2);
                throw null;
            }
        }
        SomaTextView somaTextView3 = this.binding.ICustomTabsServiceStub;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.FlutterError(somaTextView3);
    }

    public final void setInfoText2(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.infoText2 = str;
        if (str == null || !(!StringsKt.isBlank(r11))) {
            SomaTextView somaTextView = this.binding.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        int i4 = FlutterError + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        SomaTextView somaTextView2 = this.binding.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.WakelockPlusApi.setText(this.infoText2);
    }

    public final void setTitleText3(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.titleText3 = str;
        String str2 = str;
        if (str2 != null) {
            int i5 = i2 + 113;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (!StringsKt.isBlank(str2)) {
                int i7 = FlutterError + 51;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                SomaTextView somaTextView = this.binding.IEngagementSignalsCallbackDefault;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.IEngagementSignalsCallbackDefault.setText(this.titleText3);
                int i9 = ColorUtilsCompanion + 109;
                FlutterError = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 50 / 0;
                    return;
                }
                return;
            }
        }
        SomaTextView somaTextView2 = this.binding.IEngagementSignalsCallbackDefault;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
    }

    public final void setInfoText3(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.infoText3 = str;
            throw null;
        }
        this.infoText3 = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        int i3 = ColorUtilsCompanion + 65;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            SomaTextView somaTextView2 = this.binding.ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.binding.ToggleMessage.setText(this.infoText3);
            return;
        }
        SomaTextView somaTextView3 = this.binding.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.ToggleMessage.setText(this.infoText3);
        obj.hashCode();
        throw null;
    }

    public final void setTitleText4(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.titleText4 = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.ICustomTabsService_Parcel;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        int i4 = FlutterError + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            SomaTextView somaTextView2 = this.binding.ICustomTabsService_Parcel;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.binding.ICustomTabsService_Parcel.setText(this.titleText4);
            return;
        }
        SomaTextView somaTextView3 = this.binding.ICustomTabsService_Parcel;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.ICustomTabsService_Parcel.setText(this.titleText4);
        int i5 = 38 / 0;
    }

    public final void setInfoText4(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.infoText4 = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.ArtificialStackFrames;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            int i4 = ColorUtilsCompanion + 37;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 61 / 0;
                return;
            }
            return;
        }
        int i6 = FlutterError + 81;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        SomaTextView somaTextView2 = this.binding.ArtificialStackFrames;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.ArtificialStackFrames.setText(this.infoText4);
    }

    public final void setTitleText5(String str) {
        int i = 2 % 2;
        this.titleText5 = str;
        String str2 = str;
        Object obj = null;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.IEngagementSignalsCallbackStubProxy;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            int i2 = FlutterError + 61;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        int i3 = ColorUtilsCompanion + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        SomaTextView somaTextView2 = this.binding.IEngagementSignalsCallbackStubProxy;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.IEngagementSignalsCallbackStubProxy.setText(this.titleText5);
        int i5 = ColorUtilsCompanion + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r11) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        r11 = r10.binding.WakelockPlusApiCompanioncodec2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new java.lang.Object[]{r11}, -178984740, com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        r10.binding.WakelockPlusApiCompanioncodec2.setText(r10.infoText5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r11) != true) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setInfoText5(java.lang.String r11) {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.card.ServiceDetailCard.ColorUtilsCompanion
            r2 = 1
            int r1 = r1 + r2
            int r3 = r1 % 128
            br.com.xpinc.stock.widget.card.ServiceDetailCard.FlutterError = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L6f
            r10.infoText5 = r11
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            java.lang.String r1 = ""
            if (r11 == 0) goto L62
            int r3 = r3 + 29
            int r4 = r3 % 128
            br.com.xpinc.stock.widget.card.ServiceDetailCard.ColorUtilsCompanion = r4
            int r3 = r3 % r0
            r0 = 0
            if (r3 == 0) goto L2a
            boolean r11 = kotlin.text.StringsKt.isBlank(r11)
            r3 = 45
            int r3 = r3 / r0
            if (r11 == r2) goto L62
            goto L30
        L2a:
            boolean r11 = kotlin.text.StringsKt.isBlank(r11)
            if (r11 != 0) goto L62
        L30:
            br.com.xpinc.stock.widget.databinding.CardServiceDetailBinding r11 = r10.binding
            com.xpinc.soma.typography.SomaTextView r11 = r11.WakelockPlusApiCompanioncodec2
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r1)
            android.view.View r11 = (android.view.View) r11
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r6[r0] = r11
            int r5 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r3 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r4 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r8 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r7 = -178984740(0xfffffffff554e8dc, float:-2.69895E32)
            r9 = 178984742(0xaab1726, float:1.6475408E-32)
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r3, r4, r5, r6, r7, r8, r9)
            br.com.xpinc.stock.widget.databinding.CardServiceDetailBinding r11 = r10.binding
            com.xpinc.soma.typography.SomaTextView r11 = r11.WakelockPlusApiCompanioncodec2
            java.lang.String r0 = r10.infoText5
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r11.setText(r0)
            return
        L62:
            br.com.xpinc.stock.widget.databinding.CardServiceDetailBinding r11 = r10.binding
            com.xpinc.soma.typography.SomaTextView r11 = r11.WakelockPlusApiCompanioncodec2
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r1)
            android.view.View r11 = (android.view.View) r11
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r11)
            return
        L6f:
            r10.infoText5 = r11
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            r11 = 0
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.card.ServiceDetailCard.setInfoText5(java.lang.String):void");
    }

    public final void setTitleText6(String str) {
        int i = 2 % 2;
        this.titleText6 = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.IPostMessageService;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            int i2 = FlutterError + 95;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = ColorUtilsCompanion + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            SomaTextView somaTextView2 = this.binding.IPostMessageService;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.binding.IPostMessageService.setText(this.titleText6);
            return;
        }
        SomaTextView somaTextView3 = this.binding.IPostMessageService;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.IPostMessageService.setText(this.titleText6);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setInfoText6(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.infoText6 = str;
        if (str != null) {
            int i5 = i2 + 87;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (!StringsKt.isBlank(r9)) {
                SomaTextView somaTextView = this.binding.WakelockPlusApiCompanionExternalSyntheticLambda0;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.WakelockPlusApiCompanionExternalSyntheticLambda0.setText(this.infoText6);
                return;
            }
        }
        SomaTextView somaTextView2 = this.binding.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
    }

    public final void setTitleText7(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.titleText7 = str;
            obj.hashCode();
            throw null;
        }
        this.titleText7 = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.IPostMessageServiceDefault;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        int i3 = ColorUtilsCompanion + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            SomaTextView somaTextView2 = this.binding.IPostMessageServiceDefault;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.binding.IPostMessageServiceDefault.setText(this.titleText7);
            return;
        }
        SomaTextView somaTextView3 = this.binding.IPostMessageServiceDefault;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.IPostMessageServiceDefault.setText(this.titleText7);
        obj.hashCode();
        throw null;
    }

    public final void setInfoText7(String str) {
        int i = 2 % 2;
        this.infoText7 = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SomaTextView somaTextView2 = this.binding.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.WakelockPlusApiCompanionExternalSyntheticLambda1.setText(this.infoText7);
        int i4 = ColorUtilsCompanion + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTitleText8(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.titleText8 = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.IEngagementSignalsCallbackStub;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        int i4 = FlutterError + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            SomaTextView somaTextView2 = this.binding.IEngagementSignalsCallbackStub;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.binding.IEngagementSignalsCallbackStub.setText(this.titleText8);
            return;
        }
        SomaTextView somaTextView3 = this.binding.IEngagementSignalsCallbackStub;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.IEngagementSignalsCallbackStub.setText(this.titleText8);
        int i5 = 50 / 0;
    }

    public final void setInfoText8(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.infoText8 = str;
        String str2 = str;
        if (str2 != null) {
            int i5 = i3 + 19;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (!StringsKt.isBlank(str2)) {
                int i7 = ColorUtilsCompanion + 19;
                FlutterError = i7 % 128;
                if (i7 % 2 != 0) {
                    SomaTextView somaTextView = this.binding.WakelockPlusApiCodec;
                    Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                    ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                    this.binding.WakelockPlusApiCodec.setText(this.infoText8);
                    return;
                }
                SomaTextView somaTextView2 = this.binding.WakelockPlusApiCodec;
                Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.WakelockPlusApiCodec.setText(this.infoText8);
                throw null;
            }
        }
        SomaTextView somaTextView3 = this.binding.WakelockPlusApiCodec;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.FlutterError(somaTextView3);
        int i8 = ColorUtilsCompanion + 117;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
    }

    public final void setTitleText9(String str) {
        int i = 2 % 2;
        this.titleText9 = str;
        String str2 = str;
        if (str2 != null) {
            int i2 = FlutterError + 29;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (!StringsKt.isBlank(str2)) {
                int i4 = ColorUtilsCompanion + 33;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    SomaTextView somaTextView = this.binding.IEngagementSignalsCallback_Parcel;
                    Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                    ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                    this.binding.IEngagementSignalsCallback_Parcel.setText(this.titleText9);
                    return;
                }
                SomaTextView somaTextView2 = this.binding.IEngagementSignalsCallback_Parcel;
                Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.IEngagementSignalsCallback_Parcel.setText(this.titleText9);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        SomaTextView somaTextView3 = this.binding.IEngagementSignalsCallback_Parcel;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.FlutterError(somaTextView3);
    }

    public final void setInfoText9(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            this.infoText9 = str;
            obj.hashCode();
            throw null;
        }
        this.infoText9 = str;
        String str2 = str;
        if (str2 != null) {
            int i4 = i2 + 3;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if (!StringsKt.isBlank(str2)) {
                int i6 = FlutterError + 39;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                SomaTextView somaTextView = this.binding.ICustomTabsCallbackDefault;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.ICustomTabsCallbackDefault.setText(this.infoText9);
                int i8 = FlutterError + 105;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    throw null;
                }
                return;
            }
        }
        SomaTextView somaTextView2 = this.binding.ICustomTabsCallbackDefault;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
    }

    public final void setTitleText10(String str) {
        int i = 2 % 2;
        this.titleText10 = str;
        String str2 = str;
        if (str2 != null) {
            int i2 = FlutterError + 29;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                StringsKt.isBlank(str2);
                throw null;
            }
            if (!StringsKt.isBlank(str2)) {
                int i3 = FlutterError + 39;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaTextView somaTextView = this.binding.ICustomTabsCallbackStubProxy;
                    Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                    ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                    this.binding.ICustomTabsCallbackStubProxy.setText(this.titleText10);
                    return;
                }
                SomaTextView somaTextView2 = this.binding.ICustomTabsCallbackStubProxy;
                Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.ICustomTabsCallbackStubProxy.setText(this.titleText10);
                int i4 = 51 / 0;
                return;
            }
        }
        SomaTextView somaTextView3 = this.binding.ICustomTabsCallbackStubProxy;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.FlutterError(somaTextView3);
    }

    public final void setInfoText10(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.infoText10 = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            int i4 = ColorUtilsCompanion + 77;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        int i6 = ColorUtilsCompanion + 27;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        SomaTextView somaTextView2 = this.binding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.IsEnabledMessageCompanion.setText(this.infoText10);
    }

    public final void setTitleText11(String str) {
        int i = 2 % 2;
        this.titleText11 = str;
        String str2 = str;
        if (str2 != null) {
            int i2 = ColorUtilsCompanion + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            if (!StringsKt.isBlank(str2)) {
                SomaTextView somaTextView = this.binding.ICustomTabsService;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.ICustomTabsService.setText(this.titleText11);
                return;
            }
        }
        SomaTextView somaTextView2 = this.binding.ICustomTabsService;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
        int i4 = ColorUtilsCompanion + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[PHI: r12
      0x0021: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v13 java.lang.String) binds: [B:8:0x001f, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setInfoText11(java.lang.String r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.card.ServiceDetailCard.ColorUtilsCompanion
            int r2 = r1 + 87
            int r3 = r2 % 128
            br.com.xpinc.stock.widget.card.ServiceDetailCard.FlutterError = r3
            int r2 = r2 % r0
            r3 = 0
            java.lang.String r4 = ""
            if (r2 != 0) goto L1b
            r11.infoText11 = r12
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            r2 = 46
            int r2 = r2 / r3
            if (r12 == 0) goto L6b
            goto L21
        L1b:
            r11.infoText11 = r12
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            if (r12 == 0) goto L6b
        L21:
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.card.ServiceDetailCard.FlutterError = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L63
            boolean r12 = kotlin.text.StringsKt.isBlank(r12)
            if (r12 != 0) goto L6b
            br.com.xpinc.stock.widget.databinding.CardServiceDetailBinding r12 = r11.binding
            com.xpinc.soma.typography.SomaTextView r12 = r12.WakelockPlusApiCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r4)
            android.view.View r12 = (android.view.View) r12
            r0 = 1
            java.lang.Object[] r7 = new java.lang.Object[r0]
            r7[r3] = r12
            int r6 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r4 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r5 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r9 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r8 = -178984740(0xfffffffff554e8dc, float:-2.69895E32)
            r10 = 178984742(0xaab1726, float:1.6475408E-32)
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r4, r5, r6, r7, r8, r9, r10)
            br.com.xpinc.stock.widget.databinding.CardServiceDetailBinding r12 = r11.binding
            com.xpinc.soma.typography.SomaTextView r12 = r12.WakelockPlusApiCompanion
            java.lang.String r0 = r11.infoText11
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r12.setText(r0)
            return
        L63:
            kotlin.text.StringsKt.isBlank(r12)
            r12 = 0
            r12.hashCode()
            throw r12
        L6b:
            br.com.xpinc.stock.widget.databinding.CardServiceDetailBinding r12 = r11.binding
            com.xpinc.soma.typography.SomaTextView r12 = r12.WakelockPlusApiCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r4)
            android.view.View r12 = (android.view.View) r12
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.card.ServiceDetailCard.setInfoText11(java.lang.String):void");
    }

    public final void setTitleText12(String str) {
        int i = 2 % 2;
        this.titleText12 = str;
        String str2 = str;
        if (str2 != null) {
            int i2 = ColorUtilsCompanion + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            if (!StringsKt.isBlank(str2)) {
                int i4 = ColorUtilsCompanion + 13;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                SomaTextView somaTextView = this.binding.ICustomTabsServiceStubProxy;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.ICustomTabsServiceStubProxy.setText(this.titleText12);
                return;
            }
        }
        SomaTextView somaTextView2 = this.binding.ICustomTabsServiceStubProxy;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
    }

    public final void setInfoText12(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.infoText12 = str;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.infoText12 = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        int i3 = FlutterError + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaTextView somaTextView2 = this.binding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.Messages_gKt.setText(this.infoText12);
    }

    public final void setTitleText13(String str) {
        int i = 2 % 2;
        this.titleText13 = str;
        String str2 = str;
        if (str2 != null) {
            int i2 = ColorUtilsCompanion + 83;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            if (!StringsKt.isBlank(str2)) {
                int i4 = ColorUtilsCompanion + 73;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                SomaTextView somaTextView = this.binding.IEngagementSignalsCallback;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.IEngagementSignalsCallback.setText(this.titleText13);
                return;
            }
        }
        SomaTextView somaTextView2 = this.binding.IEngagementSignalsCallback;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
    }

    public final void setInfoText13(String str) {
        int i = 2 % 2;
        this.infoText13 = str;
        String str2 = str;
        if (str2 != null) {
            int i2 = ColorUtilsCompanion + 117;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                StringsKt.isBlank(str2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!StringsKt.isBlank(str2)) {
                int i3 = FlutterError + 1;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SomaTextView somaTextView = this.binding.ToggleMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.ToggleMessageCompanion.setText(this.infoText13);
                return;
            }
        }
        SomaTextView somaTextView2 = this.binding.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0050, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0051, code lost:
    
        r13 = r12.binding.IsEnabledMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r13);
        r13 = br.com.xpinc.stock.widget.card.ServiceDetailCard.FlutterError + 7;
        br.com.xpinc.stock.widget.card.ServiceDetailCard.ColorUtilsCompanion = r13 % 128;
        r13 = r13 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0066, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r13, java.lang.Boolean.TRUE) != true) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r13, java.lang.Boolean.TRUE) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
    
        r13 = r12.binding.IsEnabledMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new java.lang.Object[]{r13}, -178984740, com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setShowLayoutButton(java.lang.Boolean r13) {
        /*
            r12 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.card.ServiceDetailCard.FlutterError
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.card.ServiceDetailCard.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            r4 = 0
            if (r1 == 0) goto L20
            r12.showLayoutButton = r13
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r1)
            r1 = 56
            int r1 = r1 / r4
            if (r13 == r2) goto L2a
            goto L51
        L20:
            r12.showLayoutButton = r13
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r1)
            if (r13 == 0) goto L51
        L2a:
            br.com.xpinc.stock.widget.databinding.CardServiceDetailBinding r13 = r12.binding
            androidx.appcompat.widget.LinearLayoutCompat r13 = r13.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r3)
            android.view.View r13 = (android.view.View) r13
            java.lang.Object[] r8 = new java.lang.Object[r2]
            r8[r4] = r13
            int r7 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r5 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r6 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r10 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r9 = -178984740(0xfffffffff554e8dc, float:-2.69895E32)
            r11 = 178984742(0xaab1726, float:1.6475408E-32)
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r5, r6, r7, r8, r9, r10, r11)
            return
        L51:
            br.com.xpinc.stock.widget.databinding.CardServiceDetailBinding r13 = r12.binding
            androidx.appcompat.widget.LinearLayoutCompat r13 = r13.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r3)
            android.view.View r13 = (android.view.View) r13
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r13)
            int r13 = br.com.xpinc.stock.widget.card.ServiceDetailCard.FlutterError
            int r13 = r13 + 7
            int r1 = r13 % 128
            br.com.xpinc.stock.widget.card.ServiceDetailCard.ColorUtilsCompanion = r1
            int r13 = r13 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.card.ServiceDetailCard.setShowLayoutButton(java.lang.Boolean):void");
    }

    public final void setDynamicSpace(Boolean bool) {
        int i = 2 % 2;
        this.dynamicSpace = bool;
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            View view = this.binding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(view, "");
            ExtentionsKt.FlutterError(view);
            return;
        }
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        View view2 = this.binding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(view2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{view2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        int i4 = FlutterError + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setPrimaryButtonText(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.primaryButtonText = str;
        String str2 = str;
        if (str2 != null) {
            int i5 = i3 + 47;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            if (!StringsKt.isBlank(str2)) {
                SomaButton somaButton = this.binding.ICustomTabsCallback;
                Intrinsics.checkNotNullExpressionValue(somaButton, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaButton}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.ICustomTabsCallback.setText(this.primaryButtonText);
                int i7 = FlutterError + 111;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return;
            }
        }
        SomaButton somaButton2 = this.binding.ICustomTabsCallback;
        Intrinsics.checkNotNullExpressionValue(somaButton2, "");
        ExtentionsKt.FlutterError(somaButton2);
    }

    public final void setPrimaryButtonCallBack(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.primaryButtonCallBack = function0;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.primaryButtonCallBack = function0;
        if (function0 != null) {
            this.binding.ICustomTabsCallback.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.card.ServiceDetailCard$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 75;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    ServiceDetailCard.IsEnabledMessage(this.ColorUtils, view);
                    int i6 = ColorUtilsCompanion + 53;
                    IsEnabledMessageCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 9 / 0;
                    }
                }
            });
            int i3 = ColorUtilsCompanion + 73;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private static final void ColorUtils(ServiceDetailCard serviceDetailCard) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(serviceDetailCard, "");
        Function0<Unit> function0 = serviceDetailCard.primaryButtonCallBack;
        if (function0 != null) {
            int i4 = ColorUtilsCompanion + 31;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            function0.invoke();
            if (i5 == 0) {
                throw null;
            }
        }
        int i6 = ColorUtilsCompanion + 73;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setSecondaryButtonText(String str) {
        int i = 2 % 2;
        this.secondaryButtonText = str;
        String str2 = str;
        if (str2 != null) {
            int i2 = ColorUtilsCompanion + 39;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            if (!StringsKt.isBlank(str2)) {
                int i4 = FlutterError + 119;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                SomaButton somaButton = this.binding._BOUNDARY;
                Intrinsics.checkNotNullExpressionValue(somaButton, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaButton}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding._BOUNDARY.setText(this.secondaryButtonText);
                return;
            }
        }
        SomaButton somaButton2 = this.binding._BOUNDARY;
        Intrinsics.checkNotNullExpressionValue(somaButton2, "");
        ExtentionsKt.FlutterError(somaButton2);
    }

    public final void setSecondaryButtonCallBack(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.secondaryButtonCallBack = function0;
            int i3 = 51 / 0;
            if (function0 == null) {
                return;
            }
        } else {
            this.secondaryButtonCallBack = function0;
            if (function0 == null) {
                return;
            }
        }
        this.binding._BOUNDARY.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.card.ServiceDetailCard$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 19;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                ServiceDetailCard.FlutterError(this.IsEnabledMessageCompanion, view);
                if (i6 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i4 = ColorUtilsCompanion + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessage(ServiceDetailCard serviceDetailCard) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(serviceDetailCard, "");
        Function0<Unit> function0 = serviceDetailCard.secondaryButtonCallBack;
        if (function0 != null) {
            int i4 = ColorUtilsCompanion + 69;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            function0.invoke();
            if (i5 == 0) {
                throw null;
            }
        }
    }

    public final void setLinkText(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.linkText = str;
        if (str == null || !(!StringsKt.isBlank(r11))) {
            LinkText linkText = this.binding._CREATION;
            Intrinsics.checkNotNullExpressionValue(linkText, "");
            ExtentionsKt.FlutterError(linkText);
            return;
        }
        LinkText linkText2 = this.binding._CREATION;
        Intrinsics.checkNotNullExpressionValue(linkText2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{linkText2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding._CREATION.setText(this.linkText);
        int i4 = ColorUtilsCompanion + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setLinkTextCallBack(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.linkTextCallBack = function0;
        if (function0 != null) {
            this.binding._CREATION.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.card.ServiceDetailCard$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 25;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    ServiceDetailCard.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
                    int i7 = IsEnabledMessageCompanion + 23;
                    ColorUtils = i7 % 128;
                    if (i7 % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            int i4 = FlutterError + 59;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 % 3;
            }
        }
    }

    private static final void ColorUtilsCompanion(ServiceDetailCard serviceDetailCard) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(serviceDetailCard, "");
        Function0<Unit> function0 = serviceDetailCard.linkTextCallBack;
        if (function0 != null) {
            int i2 = ColorUtilsCompanion + 91;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            function0.invoke();
            int i4 = ColorUtilsCompanion + 67;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 % 5;
            }
        }
    }

    public final void setBinding(CardServiceDetailBinding cardServiceDetailBinding) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cardServiceDetailBinding, "");
        this.binding = cardServiceDetailBinding;
        int i4 = FlutterError + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 46 / 0;
        }
    }

    public final String getTitleText9() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.titleText9;
        int i5 = i3 + 9;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 82 / 0;
        }
        return str;
    }

    public final String getTitleText8() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.titleText8;
        int i4 = i3 + 41;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getTitleText7() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.titleText7;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 98 / 0;
        }
        return str;
    }

    public final String getTitleText6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.titleText6;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitleText5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.titleText5;
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 59 / 0;
        }
        return str;
    }

    public final String getTitleText4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.titleText4;
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
        return str;
    }

    public final String getTitleText3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.titleText3;
        int i5 = i2 + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getTitleText2() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.titleText2;
        int i5 = i3 + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitleText13() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.titleText13;
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitleText12() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.titleText12;
        int i5 = i2 + 11;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitleText11() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.titleText11;
        int i4 = i2 + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getTitleText10() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.titleText10;
        int i4 = i3 + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getTitleText1() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.titleText1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 25;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 81 / 0;
        }
        return str;
    }

    public final Boolean getShowLayoutButton() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.showLayoutButton;
        int i5 = i3 + 75;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String getSecondaryButtonText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.secondaryButtonText;
        int i4 = i3 + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Function0<Unit> getSecondaryButtonCallBack() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.secondaryButtonCallBack;
        int i5 = i3 + 21;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final String getPrimaryButtonText() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.primaryButtonText;
        int i4 = i2 + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
        return str;
    }

    public final Function0<Unit> getPrimaryButtonCallBack() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Function0<Unit> function0 = this.primaryButtonCallBack;
        int i4 = i2 + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return function0;
    }

    public final Function0<Unit> getLinkTextCallBack() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Function0<Unit> function0 = this.linkTextCallBack;
        int i4 = i3 + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return function0;
    }

    public final String getLinkText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.linkText;
        int i5 = i2 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getInfoText9() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.infoText9;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getInfoText8() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.infoText8;
        int i5 = i2 + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getInfoText7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.infoText7;
        int i5 = i2 + 13;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return str;
    }

    public final String getInfoText6() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.infoText6;
        }
        throw null;
    }

    public final String getInfoText5() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.infoText5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getInfoText4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.infoText4;
        int i5 = i3 + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getInfoText3() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.infoText3;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getInfoText2() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.infoText2;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getInfoText13() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.infoText13;
        int i5 = i3 + 11;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getInfoText12() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.infoText12;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getInfoText11() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.infoText11;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getInfoText10() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.infoText10;
        if (i3 != 0) {
            int i4 = 20 / 0;
        }
        return str;
    }

    public final String getInfoText1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.infoText1;
        int i5 = i2 + 87;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean getDynamicSpace() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            bool = this.dynamicSpace;
            int i4 = 94 / 0;
        } else {
            bool = this.dynamicSpace;
        }
        int i5 = i2 + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.date;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CardServiceDetailBinding getBinding() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.binding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void Messages_gKt(ServiceDetailCard serviceDetailCard, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(serviceDetailCard);
            Callback.onClick_exit();
            int i4 = FlutterError + 113;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(ServiceDetailCard serviceDetailCard, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(serviceDetailCard);
            Callback.onClick_exit();
            int i4 = FlutterError + 65;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(ServiceDetailCard serviceDetailCard, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(serviceDetailCard);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 101;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 90 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ServiceDetailCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ServiceDetailCard(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(ServiceDetailCard serviceDetailCard, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(serviceDetailCard, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(ServiceDetailCard serviceDetailCard, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(serviceDetailCard, view);
        int i4 = ColorUtilsCompanion + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(ServiceDetailCard serviceDetailCard, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(serviceDetailCard, view);
        int i4 = ColorUtilsCompanion + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
