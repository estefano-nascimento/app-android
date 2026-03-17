package br.com.xpinc.stock.analysis.assetlist.domain.model;

import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt;
import com.dynatrace.android.agent.Global;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\n*\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\n*\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u0019J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b%\u0010\u0019J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001bJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b(\u0010!J\u0010\u0010)\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b)\u0010\u0019J\u008e\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010,\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001bR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\u001b\"\u0004\b5\u00106R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u00107\u001a\u0004\b8\u0010!\"\u0004\b9\u0010:R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u00102\u001a\u0004\b;\u0010\u001b\"\u0004\b<\u00106R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00107\u001a\u0004\b=\u0010!\"\u0004\b>\u0010:R\"\u0010\t\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00102\u001a\u0004\b?\u0010\u001b\"\u0004\b@\u00106R\"\u0010\u000b\u001a\u00020\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010A\u001a\u0004\b\u000b\u0010\u0019\"\u0004\bB\u0010CR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00102\u001a\u0004\bD\u0010\u001b\"\u0004\bE\u00106R$\u0010\r\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00107\u001a\u0004\bF\u0010!\"\u0004\bG\u0010:R$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u00107\u001a\u0004\bH\u0010!\"\u0004\bI\u0010:R\"\u0010\u000f\u001a\u00020\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010A\u001a\u0004\b\u000f\u0010\u0019\"\u0004\bJ\u0010C"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;", "", "", "text", "value", "", "valueOriginal", "assetImageUrl", "oldValueOriginal", "time", "", "isSale", "symbolName", "previousClosing", "valuePercentage", "isPositive", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Z)V", "other", "merge", "(Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;)Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;", "isNotNullEmptyOrHyphen", "(Ljava/lang/String;)Z", "isNotEmptyOrHyphen", "newValueIsBiggerOrEqualThanLastValue", "()Z", "getPrice", "()Ljava/lang/String;", "getPercentage", "shouldUpdate", "component1", "component2", "component3", "()Ljava/lang/Double;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Z)Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText", "getValue", "setValue", "(Ljava/lang/String;)V", "Ljava/lang/Double;", "getValueOriginal", "setValueOriginal", "(Ljava/lang/Double;)V", "getAssetImageUrl", "setAssetImageUrl", "getOldValueOriginal", "setOldValueOriginal", "getTime", "setTime", "Z", "setSale", "(Z)V", "getSymbolName", "setSymbolName", "getPreviousClosing", "setPreviousClosing", "getValuePercentage", "setValuePercentage", "setPositive"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockAssetItemVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private String assetImageUrl;
    private boolean isPositive;
    private boolean isSale;
    private Double oldValueOriginal;
    private Double previousClosing;
    private String symbolName;
    private final String text;
    private String time;
    private String value;
    private Double valueOriginal;
    private Double valuePercentage;

    public StockAssetItemVO(String str, String str2, Double d, String str3, Double d2, String str4, boolean z, String str5, Double d3, Double d4, boolean z2) {
        Intrinsics.checkNotNullParameter(str4, "");
        this.text = str;
        this.value = str2;
        this.valueOriginal = d;
        this.assetImageUrl = str3;
        this.oldValueOriginal = d2;
        this.time = str4;
        this.isSale = z;
        this.symbolName = str5;
        this.previousClosing = d3;
        this.valuePercentage = d4;
        this.isPositive = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ StockAssetItemVO(java.lang.String r13, java.lang.String r14, java.lang.Double r15, java.lang.String r16, java.lang.Double r17, java.lang.String r18, boolean r19, java.lang.String r20, java.lang.Double r21, java.lang.Double r22, boolean r23, int r24, kotlin.jvm.internal.DefaultConstructorMarker r25) {
        /*
            r12 = this;
            r0 = r24
            r1 = r0 & 16
            r2 = 0
            r4 = 2
            if (r1 == 0) goto L1a
            java.lang.Double r1 = java.lang.Double.valueOf(r2)
            int r5 = br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.ColorUtils
            int r5 = r5 + 123
            int r6 = r5 % 128
            br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.IsEnabledMessage = r6
            int r5 = r5 % r4
            int r5 = r4 % r4
            r5 = r1
            goto L1c
        L1a:
            r5 = r17
        L1c:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L58
            int r0 = br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.IsEnabledMessage
            int r0 = r0 + 39
            int r1 = r0 % 128
            br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.ColorUtils = r1
            int r0 = r0 % r4
            r1 = 0
            if (r0 != 0) goto L32
            r0 = 77
            int r0 = r0 / r1
            if (r22 == 0) goto L44
            goto L34
        L32:
            if (r22 == 0) goto L44
        L34:
            double r6 = r22.doubleValue()
            int r0 = br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.IsEnabledMessage
            int r0 = r0 + 71
            int r8 = r0 % 128
            br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.ColorUtils = r8
            int r0 = r0 % r4
            int r0 = r4 % r4
            goto L45
        L44:
            r6 = r2
        L45:
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 < 0) goto L56
            int r0 = br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.ColorUtils
            int r0 = r0 + 97
            int r1 = r0 % 128
            br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.IsEnabledMessage = r1
            int r0 = r0 % r4
            int r4 = r4 % r4
            r0 = 1
            r11 = r0
            goto L5a
        L56:
            r11 = r1
            goto L5a
        L58:
            r11 = r23
        L5a:
            r0 = r12
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            r10 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.<init>(java.lang.String, java.lang.String, java.lang.Double, java.lang.String, java.lang.Double, java.lang.String, boolean, java.lang.String, java.lang.Double, java.lang.Double, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO merge(br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.String r1 = r6.value
            r2 = 1
            if (r1 == 0) goto L20
            boolean r1 = r5.isNotNullEmptyOrHyphen(r1)
            if (r1 != r2) goto L20
            int r1 = br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.IsEnabledMessage
            int r1 = r1 + 121
            int r3 = r1 % 128
            br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.ColorUtils = r3
            int r1 = r1 % r0
            java.lang.String r1 = r6.value
            r5.value = r1
        L20:
            java.lang.String r1 = r6.time
            boolean r1 = r5.isNotEmptyOrHyphen(r1)
            if (r1 == 0) goto L2c
            java.lang.String r1 = r6.time
            r5.time = r1
        L2c:
            java.lang.Double r1 = r5.valueOriginal
            r5.oldValueOriginal = r1
            java.lang.Double r3 = r6.valueOriginal
            if (r3 == 0) goto L3e
            int r1 = br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.IsEnabledMessage
            int r1 = r1 + 7
            int r4 = r1 % 128
            br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.ColorUtils = r4
            int r1 = r1 % r0
            r1 = r3
        L3e:
            r5.valueOriginal = r1
            boolean r1 = r6.isSale
            r5.isSale = r1
            java.lang.Double r1 = r6.previousClosing
            if (r1 != 0) goto L5b
            int r1 = br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.IsEnabledMessage
            int r1 = r1 + 37
            int r3 = r1 % 128
            br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.ColorUtils = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L56
            java.lang.Double r1 = r5.previousClosing
            goto L5b
        L56:
            r6 = 0
            r6.hashCode()
            throw r6
        L5b:
            r5.previousClosing = r1
            java.lang.Double r6 = r6.valuePercentage
            if (r6 == 0) goto L92
            int r1 = br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.ColorUtils
            int r1 = r1 + 81
            int r3 = r1 % 128
            br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.IsEnabledMessage = r3
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L7f
            java.lang.Number r6 = (java.lang.Number) r6
            double r0 = r6.doubleValue()
            java.lang.Double r6 = java.lang.Double.valueOf(r0)
            r5.valuePercentage = r6
            int r6 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r6 >= 0) goto L90
            goto L8f
        L7f:
            java.lang.Number r6 = (java.lang.Number) r6
            double r0 = r6.doubleValue()
            java.lang.Double r6 = java.lang.Double.valueOf(r0)
            r5.valuePercentage = r6
            int r6 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r6 >= 0) goto L90
        L8f:
            r2 = 0
        L90:
            r5.isPositive = r2
        L92:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO.merge(br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO):br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO");
    }

    private final boolean isNotNullEmptyOrHyphen(String str) {
        boolean zIsNotEmptyOrHyphen;
        int i = 2 % 2;
        if (str != null) {
            int i2 = ColorUtils + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            zIsNotEmptyOrHyphen = isNotEmptyOrHyphen(str);
        } else {
            zIsNotEmptyOrHyphen = false;
        }
        int i4 = IsEnabledMessage + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
        return zIsNotEmptyOrHyphen;
    }

    private final boolean isNotEmptyOrHyphen(String str) {
        int i = 2 % 2;
        String str2 = str;
        Object obj = null;
        boolean z = false;
        if (str2.length() > 0) {
            int i2 = ColorUtils + 103;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            boolean zContains$default = StringsKt.contains$default((CharSequence) str2, (CharSequence) Global.HYPHEN, false, 2, (Object) null);
            if (i3 == 0 ? !zContains$default : !zContains$default) {
                z = true;
            }
        }
        int i4 = ColorUtils + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean newValueIsBiggerOrEqualThanLastValue() {
        int i = 2 % 2;
        Double d = this.valueOriginal;
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double dDoubleValue2 = d != null ? d.doubleValue() : 0.0d;
        Double d2 = this.oldValueOriginal;
        if (d2 != null) {
            int i2 = IsEnabledMessage + 83;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                d2.doubleValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            dDoubleValue = d2.doubleValue();
            int i3 = IsEnabledMessage + 5;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 / 3;
            }
        }
        if (Double.compare(dDoubleValue2, dDoubleValue) < 0) {
            return false;
        }
        int i5 = IsEnabledMessage + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    public final String getPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (str == null) {
            Object[] objArr = {this.previousClosing};
            str = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        int i4 = IsEnabledMessage + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getPercentage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.valuePercentage;
        Object obj = null;
        String strColorUtils = d != null ? StringExtensionKt.ColorUtils(d) : null;
        int i4 = ColorUtils + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean shouldUpdate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = !Intrinsics.areEqual(this.oldValueOriginal, this.valueOriginal);
        int i4 = ColorUtils + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        String str2 = this.value;
        Double d = this.valueOriginal;
        String str3 = this.assetImageUrl;
        Double d2 = this.oldValueOriginal;
        String str4 = this.time;
        boolean z = this.isSale;
        String str5 = this.symbolName;
        Double d3 = this.previousClosing;
        Double d4 = this.valuePercentage;
        boolean z2 = this.isPositive;
        StringBuilder sb = new StringBuilder("StockAssetItemVO(text=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", valueOriginal=");
        sb.append(d);
        sb.append(", assetImageUrl=");
        sb.append(str3);
        sb.append(", oldValueOriginal=");
        sb.append(d2);
        sb.append(", time=");
        sb.append(str4);
        sb.append(", isSale=");
        sb.append(z);
        sb.append(", symbolName=");
        sb.append(str5);
        sb.append(", previousClosing=");
        sb.append(d3);
        sb.append(", valuePercentage=");
        sb.append(d4);
        sb.append(", isPositive=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setValuePercentage(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.valuePercentage = d;
        int i5 = i3 + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setValueOriginal(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.valueOriginal = d;
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
    }

    public final void setValue(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.value = str;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTime(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.time = str;
        int i4 = ColorUtils + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setSymbolName(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.symbolName = str;
        int i5 = i2 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
    }

    public final void setSale(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.isSale = z;
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPreviousClosing(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.previousClosing = d;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 77;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPositive(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.isPositive = z;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 97 / 0;
        }
    }

    public final void setOldValueOriginal(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.oldValueOriginal = d;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 81;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAssetImageUrl(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.assetImageUrl = str;
        if (i3 == 0) {
            int i4 = 21 / 0;
        }
    }

    public final boolean isSale() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isSale;
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
        return z;
    }

    public final boolean isPositive() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isPositive;
        int i5 = i3 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        String str = this.text;
        if (str == null) {
            int i2 = ColorUtils + 39;
            IsEnabledMessage = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.value;
        if (str2 == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
            int i3 = ColorUtils + 3;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 3 / 5;
            }
        }
        Double d = this.valueOriginal;
        if (d == null) {
            int i5 = ColorUtils + 5;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = d.hashCode();
        }
        String str3 = this.assetImageUrl;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        Double d2 = this.oldValueOriginal;
        int iHashCode5 = d2 == null ? 0 : d2.hashCode();
        int iHashCode6 = this.time.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isSale);
        String str4 = this.symbolName;
        int iHashCode7 = str4 == null ? 0 : str4.hashCode();
        Double d3 = this.previousClosing;
        int iHashCode8 = d3 == null ? 0 : d3.hashCode();
        Double d4 = this.valuePercentage;
        return (((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iM) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + (d4 != null ? d4.hashCode() : 0)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isPositive);
    }

    public final Double getValuePercentage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.valuePercentage;
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return d;
    }

    public final Double getValueOriginal() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.valueOriginal;
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.time;
        }
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.text;
        }
        throw null;
    }

    public final String getSymbolName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbolName;
        int i5 = i2 + 21;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getPreviousClosing() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.previousClosing;
        }
        throw null;
    }

    public final Double getOldValueOriginal() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.oldValueOriginal;
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getAssetImageUrl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.assetImageUrl;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockAssetItemVO)) {
            int i2 = ColorUtils + 27;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        StockAssetItemVO stockAssetItemVO = (StockAssetItemVO) other;
        if (!Intrinsics.areEqual(this.text, stockAssetItemVO.text) || (!Intrinsics.areEqual(this.value, stockAssetItemVO.value)) || !Intrinsics.areEqual((Object) this.valueOriginal, (Object) stockAssetItemVO.valueOriginal) || (!Intrinsics.areEqual(this.assetImageUrl, stockAssetItemVO.assetImageUrl))) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.oldValueOriginal, (Object) stockAssetItemVO.oldValueOriginal)) {
            int i4 = ColorUtils + 33;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.time, stockAssetItemVO.time)) {
            return false;
        }
        if (this.isSale != stockAssetItemVO.isSale) {
            int i6 = ColorUtils + 47;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.symbolName, stockAssetItemVO.symbolName) || (!Intrinsics.areEqual((Object) this.previousClosing, (Object) stockAssetItemVO.previousClosing))) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.valuePercentage, (Object) stockAssetItemVO.valuePercentage)) {
            int i8 = IsEnabledMessage + 79;
            ColorUtils = i8 % 128;
            return i8 % 2 == 0;
        }
        if (this.isPositive == stockAssetItemVO.isPositive) {
            return true;
        }
        int i9 = ColorUtils + 79;
        IsEnabledMessage = i9 % 128;
        return i9 % 2 != 0;
    }

    public final StockAssetItemVO copy(String text, String value, Double valueOriginal, String assetImageUrl, Double oldValueOriginal, String time, boolean isSale, String symbolName, Double previousClosing, Double valuePercentage, boolean isPositive) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(time, "");
        StockAssetItemVO stockAssetItemVO = new StockAssetItemVO(text, value, valueOriginal, assetImageUrl, oldValueOriginal, time, isSale, symbolName, previousClosing, valuePercentage, isPositive);
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stockAssetItemVO;
        }
        throw null;
    }

    public final Double component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.previousClosing;
        int i5 = i2 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbolName;
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isSale;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.time;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.oldValueOriginal;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.assetImageUrl;
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return str;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.valueOriginal;
        int i5 = i3 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isPositive;
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        return z;
    }

    public final Double component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.valuePercentage;
        int i5 = i3 + 95;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.text;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockAssetItemVO copy$default(StockAssetItemVO stockAssetItemVO, String str, String str2, Double d, String str3, Double d2, String str4, boolean z, String str5, Double d3, Double d4, boolean z2, int i, Object obj) {
        String str6;
        Double d5;
        String str7;
        Double d6;
        boolean z3;
        int i2 = 2 % 2;
        String str8 = (i & 1) != 0 ? stockAssetItemVO.text : str;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 101;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                str6 = stockAssetItemVO.value;
                int i4 = 13 / 0;
            } else {
                str6 = stockAssetItemVO.value;
            }
        } else {
            str6 = str2;
        }
        if ((i & 4) != 0) {
            d5 = stockAssetItemVO.valueOriginal;
            int i5 = ColorUtils + 33;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        } else {
            d5 = d;
        }
        String str9 = (i & 8) != 0 ? stockAssetItemVO.assetImageUrl : str3;
        Double d7 = (i & 16) != 0 ? stockAssetItemVO.oldValueOriginal : d2;
        if ((i & 32) != 0) {
            int i7 = IsEnabledMessage + 41;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str7 = stockAssetItemVO.time;
        } else {
            str7 = str4;
        }
        boolean z4 = (i & 64) != 0 ? stockAssetItemVO.isSale : z;
        String str10 = (i & 128) != 0 ? stockAssetItemVO.symbolName : str5;
        if ((i & 256) != 0) {
            d6 = stockAssetItemVO.previousClosing;
            int i9 = IsEnabledMessage + 99;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
        } else {
            d6 = d3;
        }
        Double d8 = (i & 512) != 0 ? stockAssetItemVO.valuePercentage : d4;
        if ((i & 1024) != 0) {
            int i11 = ColorUtils + 39;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            z3 = stockAssetItemVO.isPositive;
        } else {
            z3 = z2;
        }
        return stockAssetItemVO.copy(str8, str6, d5, str9, d7, str7, z4, str10, d6, d8, z3);
    }
}
