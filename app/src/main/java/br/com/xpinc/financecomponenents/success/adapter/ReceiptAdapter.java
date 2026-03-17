package br.com.xpinc.financecomponenents.success.adapter;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.footer.FooterInfoView;
import br.com.xpinc.financecomponenents.success.model.Receipt;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOInfo;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOSections;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOStatus;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOStatusIcon;
import br.com.xpinc.mobile.soma.cells.SomaXpStatusCell;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda10;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0004'()*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0012J\u0015\u0010\u000f\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001c¢\u0006\u0004\b\u000f\u0010\u001eR\u0018\u0010\r\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\"R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010%R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010%"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter;", "Landroid/widget/BaseAdapter;", "<init>", "()V", "", "p0", "Landroid/view/View;", "p1", "Landroid/view/ViewGroup;", "p2", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter$BaseViewHolder;", "ColorUtils", "(I)Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter$BaseViewHolder;", "IsEnabledMessage", "(ILandroid/view/ViewGroup;)Landroid/view/View;", "getViewTypeCount", "()I", "getItemViewType", "(I)I", "Lbr/com/xpinc/financecomponenents/success/model/Receipt;", "FlutterError", "(I)Lbr/com/xpinc/financecomponenents/success/model/Receipt;", "", "getItemId", "(I)J", "getCount", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", "", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;)V", "WakelockPlusApi", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", "", "Ljava/util/List;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "I", "ToggleMessage", "BaseViewHolder", "ItemViewHolder", "FooterViewHolder", "ViewMoreViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ReceiptAdapter extends BaseAdapter {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private ReceiptVOSections ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private List<Receipt> ColorUtilsCompanion = new ArrayList();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage = 2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int FlutterError = 2;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter$BaseViewHolder;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class BaseViewHolder {
    }

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8 = ~i2;
        int i9 = ~i4;
        int i10 = ~(i8 | i9);
        int i11 = (~((~i3) | i9)) | i10;
        int i12 = i2 | i4;
        int i13 = (~(i3 | i9)) | i10;
        int i14 = i2 + i4 + i5 + (1258674323 * i6) + ((-126594725) * i);
        int i15 = i14 * i14;
        int i16 = ((-1449289074) * i2) + 1954676736 + ((-212912869) * i4) + (i11 * (-1236376205)) + (i12 * (-1236376205)) + ((-1236376205) * i13) + (1609302016 * i5) + (881065984 * i6) + ((-991690752) * i) + ((-541982720) * i15);
        int i17 = ((i2 * (-1656160718)) - 817430035) + (i4 * (-1656161339)) + (i11 * 621) + (i12 * 621) + (i13 * 621) + (i5 * (-1656160097)) + (i6 * (-2121497779)) + (i * 1378977669) + (i15 * (-275906560));
        if (i16 + (i17 * i17 * (-372375552)) == 1) {
            return IsEnabledMessage(objArr);
        }
        ReceiptAdapter receiptAdapter = (ReceiptAdapter) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i18 = 2 % 2;
        int i19 = WakelockPlusApiCompanion + 93;
        Messages_gKt = i19 % 128;
        if (i19 % 2 == 0 ? iIntValue != receiptAdapter.getCount() - 2 : iIntValue != receiptAdapter.getCount() / 2) {
            i7 = iIntValue == receiptAdapter.getCount() - 1 ? receiptAdapter.FlutterError : receiptAdapter.ToggleMessage;
        } else {
            i7 = receiptAdapter.IsEnabledMessageCompanion;
            int i20 = Messages_gKt + 13;
            WakelockPlusApiCompanion = i20 % 128;
            int i21 = i20 % 2;
        }
        return Integer.valueOf(i7);
    }

    public static final /* synthetic */ ReceiptVOSections ColorUtilsCompanion(ReceiptAdapter receiptAdapter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ReceiptVOSections receiptVOSections = receiptAdapter.ColorUtils;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 1;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 45 / 0;
        }
        return receiptVOSections;
    }

    @Override // android.widget.Adapter
    public final /* synthetic */ Object getItem(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            FlutterError(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Receipt receiptFlutterError = FlutterError(i);
        int i4 = WakelockPlusApiCompanion + 23;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return receiptFlutterError;
    }

    @Override // android.widget.Adapter
    public final View getView(int p0, View p1, ViewGroup p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int itemViewType = getItemViewType(p0);
        BaseViewHolder baseViewHolder = (BaseViewHolder) ColorUtils(new Object[]{this, Integer.valueOf(itemViewType)}, CardManager$$ExternalSyntheticLambda10.FlutterError(), -1288351689, CardManager$$ExternalSyntheticLambda10.FlutterError(), 1288351690, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError());
        if (p1 == null) {
            p1 = IsEnabledMessage(itemViewType, p2);
            p1.setTag(baseViewHolder);
        } else {
            Object tag = p1.getTag();
            Intrinsics.checkNotNull(tag, "");
            baseViewHolder = (BaseViewHolder) tag;
        }
        if (baseViewHolder instanceof ItemViewHolder) {
            Intrinsics.checkNotNull(p1);
            ItemViewHolder.IsEnabledMessage(p1, FlutterError(p0));
        } else if (baseViewHolder instanceof FooterViewHolder) {
            int i4 = WakelockPlusApiCompanion + 71;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.checkNotNull(p1, "");
            ((FooterViewHolder) baseViewHolder).IsEnabledMessage((FooterInfoView) p1);
            int i6 = Messages_gKt + 75;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else if (baseViewHolder instanceof ViewMoreViewHolder) {
            Intrinsics.checkNotNull(p1, "");
            ((ViewMoreViewHolder) baseViewHolder).IsEnabledMessageCompanion((SomaXpStatusCell) p1);
        }
        Intrinsics.checkNotNull(p1);
        return p1;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ReceiptAdapter receiptAdapter = (ReceiptAdapter) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ItemViewHolder footerViewHolder = iIntValue == receiptAdapter.IsEnabledMessageCompanion ? receiptAdapter.new FooterViewHolder() : iIntValue == receiptAdapter.FlutterError ? receiptAdapter.new ViewMoreViewHolder() : new ItemViewHolder();
        int i4 = WakelockPlusApiCompanion + 103;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return footerViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.util.AttributeSet, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Number, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    private final View IsEnabledMessage(int p0, ViewGroup p1) {
        int i = 2;
        int i2 = 2 % 2;
        ?? ValueOf = 0;
        ValueOf = 0;
        if (p0 == this.IsEnabledMessageCompanion) {
            Intrinsics.checkNotNull(p1);
            Context context = p1.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            return new FooterInfoView(context, ValueOf, i, ValueOf);
        }
        if (p0 != this.FlutterError) {
            Intrinsics.checkNotNull(p1);
            Context context2 = p1.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            return new SomaXpInfoSheetView(context2, null, 0, SomaXpInfoSheetView.InfoType.ToggleMessageCompanion, 6, null);
        }
        Intrinsics.checkNotNull(p1);
        Context context3 = p1.getContext();
        ReceiptVOSections receiptVOSections = this.ColorUtils;
        Intrinsics.checkNotNull(receiptVOSections);
        ReceiptVOStatus status = receiptVOSections.getStatus();
        if (status != null) {
            int i3 = Messages_gKt + 101;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            ReceiptVOStatusIcon icon = status.getIcon();
            if (icon != null) {
                int i5 = Messages_gKt + 45;
                WakelockPlusApiCompanion = i5 % 128;
                int i6 = i5 % 2;
                ValueOf = Integer.valueOf(icon.getThemeRes());
            }
        }
        Intrinsics.checkNotNull(ValueOf);
        return new SomaXpStatusCell(new ContextThemeWrapper(context3, ValueOf.intValue()), null, 0, 0, 8, null);
    }

    private Receipt FlutterError(int p0) {
        Receipt receipt;
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            receipt = this.ColorUtilsCompanion.get(p0);
            int i3 = 44 / 0;
        } else {
            receipt = this.ColorUtilsCompanion.get(p0);
        }
        int i4 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return receipt;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        int size;
        int i = 2 % 2;
        if (!this.ColorUtilsCompanion.isEmpty()) {
            int i2 = WakelockPlusApiCompanion + 117;
            Messages_gKt = i2 % 128;
            size = i2 % 2 != 0 ? this.ColorUtilsCompanion.size() * this.IsEnabledMessage : this.ColorUtilsCompanion.size() + this.IsEnabledMessage;
        } else {
            size = 0;
        }
        int i3 = WakelockPlusApiCompanion + 125;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 61 / 0;
        }
        return size;
    }

    public final void IsEnabledMessage(ReceiptVOSections p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.clear();
        this.ColorUtilsCompanion.addAll(p0.getReceipts());
        this.ColorUtils = p0;
        notifyDataSetChanged();
        int i4 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter$ItemViewHolder;", "Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter$BaseViewHolder;", "<init>", "()V", "Landroid/view/View;", "p0", "Lbr/com/xpinc/financecomponenents/success/model/Receipt;", "p1", "", "IsEnabledMessage", "(Landroid/view/View;Lbr/com/xpinc/financecomponenents/success/model/Receipt;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class ItemViewHolder extends BaseViewHolder {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static void IsEnabledMessage(View p0, Receipt p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 23;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            SomaXpInfoSheetView somaXpInfoSheetView = (SomaXpInfoSheetView) p0;
            somaXpInfoSheetView.setLabel(p1.getLabel());
            somaXpInfoSheetView.setValue(p1.getValue());
            ((TextView) p0.findViewById(R.id.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver)).setMaxLines(Integer.MAX_VALUE);
            ((TextView) p0.findViewById(R.id.MediaControllerCompatMediaControllerImplApi21)).setMaxLines(Integer.MAX_VALUE);
            int i4 = IsEnabledMessageCompanion + 53;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter$FooterViewHolder;", "Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter$BaseViewHolder;", "<init>", "(Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter;)V", "Lbr/com/xpinc/financecomponenents/footer/FooterInfoView;", "p0", "", "IsEnabledMessage", "(Lbr/com/xpinc/financecomponenents/footer/FooterInfoView;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    final class FooterViewHolder extends BaseViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        public FooterViewHolder() {
        }

        public final void IsEnabledMessage(FooterInfoView p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 45;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ReceiptVOSections receiptVOSectionsColorUtilsCompanion = ReceiptAdapter.ColorUtilsCompanion(ReceiptAdapter.this);
            if (receiptVOSectionsColorUtilsCompanion != null) {
                int i4 = IsEnabledMessageCompanion + 51;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                ReceiptVOInfo info = receiptVOSectionsColorUtilsCompanion.getInfo();
                if (info != null) {
                    p0.setValueText(info.getText());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter$ViewMoreViewHolder;", "Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter$BaseViewHolder;", "<init>", "(Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter;)V", "Lbr/com/xpinc/mobile/soma/cells/SomaXpStatusCell;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/soma/cells/SomaXpStatusCell;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    final class ViewMoreViewHolder extends BaseViewHolder {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        public ViewMoreViewHolder() {
        }

        public final void IsEnabledMessageCompanion(SomaXpStatusCell p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ReceiptVOSections receiptVOSectionsColorUtilsCompanion = ReceiptAdapter.ColorUtilsCompanion(ReceiptAdapter.this);
            if (receiptVOSectionsColorUtilsCompanion != null) {
                int i2 = ColorUtils + 67;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                ReceiptVOStatus status = receiptVOSectionsColorUtilsCompanion.getStatus();
                if (status != null) {
                    int i4 = FlutterError + 61;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    p0.setBackgroundColor(ContextCompat.getColor(p0.getContext(), R.color.Messages_gKt));
                    p0.setDescription(status.getDescription());
                    p0.setIcon(status.getIcon().getIconRes());
                    p0.setTitle(status.getTitle());
                    int i6 = ColorUtils + 45;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                }
            }
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return 3;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int p0) {
        return ((Integer) ColorUtils(new Object[]{this, Integer.valueOf(p0)}, CardManager$$ExternalSyntheticLambda10.FlutterError(), -1810856133, CardManager$$ExternalSyntheticLambda10.FlutterError(), 1810856133, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError())).intValue();
    }

    @Override // android.widget.Adapter
    public final long getItemId(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 37;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = p0;
        int i4 = i2 + 75;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return j;
    }

    private final BaseViewHolder ColorUtils(int p0) {
        return (BaseViewHolder) ColorUtils(new Object[]{this, Integer.valueOf(p0)}, CardManager$$ExternalSyntheticLambda10.FlutterError(), -1288351689, CardManager$$ExternalSyntheticLambda10.FlutterError(), 1288351690, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError());
    }
}
