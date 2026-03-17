package br.com.xpinc.credit.component.adapter.viewholder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.component.data.model.CardContract;
import br.com.xpinc.credit.component.databinding.ViewContractItemBinding;
import br.com.xpinc.credit.component.ui.LoadingIconButton;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.SomaBadgeNotification;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jk\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u001b\u0010\r\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\n¢\u0006\u0002\b\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\t2/\u0010\u000f\u001a+\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013JH\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00072/\u0010\b\u001a+\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0016\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/credit/component/adapter/viewholder/CardItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/component/databinding/ViewContractItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/credit/component/databinding/ViewContractItemBinding;)V", "", "Lbr/com/xpinc/credit/component/data/model/CardContract;", "p1", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "", "p2", "Lkotlin/Function3;", "p3", "ColorUtilsCompanion", "(ILbr/com/xpinc/credit/component/data/model/CardContract;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "IsEnabledMessage", "(Lbr/com/xpinc/credit/component/data/model/CardContract;)V", "ColorUtils", "(Lbr/com/xpinc/credit/component/data/model/CardContract;Lkotlin/jvm/functions/Function3;)V", "Lbr/com/xpinc/credit/component/databinding/ViewContractItemBinding;", "IsEnabledMessageCompanion", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardItemViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final ViewContractItemBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public int ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardItemViewHolder(ViewContractItemBinding viewContractItemBinding) {
        super(viewContractItemBinding.getRoot());
        Intrinsics.checkNotNullParameter(viewContractItemBinding, "");
        this.IsEnabledMessage = viewContractItemBinding;
        this.ColorUtilsCompanion = -1;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, CardContract cardContract) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cardContract, "");
        function1.invoke(cardContract.getButton().getAction());
        int i4 = FlutterError + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(int r6, final br.com.xpinc.credit.component.data.model.CardContract r7, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r8, kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.String, ? super java.lang.Integer, kotlin.Unit> r9) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            r5.ColorUtilsCompanion = r6
            br.com.xpinc.credit.component.databinding.ViewContractItemBinding r6 = r5.IsEnabledMessage
            com.xpinc.soma.typography.SomaTextView r1 = r6.WakelockPlusApi
            java.lang.String r2 = r7.getTitle()
            r3 = 0
            com.xpinc.soma.utils.Style[] r4 = new com.xpinc.soma.utils.Style[r3]
            android.text.SpannableStringBuilder r2 = com.xpinc.soma.utils.StyleTextExtensionKt.IsEnabledMessage(r2, r4)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.setText(r2)
            com.xpinc.soma.typography.SomaTextView r1 = r6.IsEnabledMessageCompanion
            java.lang.String r2 = r7.getSubtitle()
            com.xpinc.soma.utils.Style[] r4 = new com.xpinc.soma.utils.Style[r3]
            android.text.SpannableStringBuilder r2 = com.xpinc.soma.utils.StyleTextExtensionKt.IsEnabledMessage(r2, r4)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.setText(r2)
            androidx.recyclerview.widget.RecyclerView r1 = r6.IsEnabledMessage
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            br.com.xpinc.credit.component.databinding.ViewContractItemBinding r4 = r5.IsEnabledMessage
            android.view.View r4 = r4.getRoot()
            android.content.Context r4 = r4.getContext()
            r2.<init>(r4)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = (androidx.recyclerview.widget.RecyclerView.LayoutManager) r2
            r1.setLayoutManager(r2)
            androidx.recyclerview.widget.RecyclerView r1 = r6.IsEnabledMessage
            br.com.xpinc.credit.component.adapter.CardItemBodyAdapter r2 = new br.com.xpinc.credit.component.adapter.CardItemBodyAdapter
            java.util.List r4 = r7.getData()
            r2.<init>(r4)
            androidx.recyclerview.widget.RecyclerView$Adapter r2 = (androidx.recyclerview.widget.RecyclerView.Adapter) r2
            r1.setAdapter(r2)
            br.com.xpinc.credit.component.data.model.CardButton r1 = r7.getButton()
            if (r1 == 0) goto L85
            int r1 = br.com.xpinc.credit.component.adapter.viewholder.CardItemViewHolder.FlutterError
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xpinc.credit.component.adapter.viewholder.CardItemViewHolder.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r8 == 0) goto L85
            com.xpinc.soma.buttons.SomaButton r0 = r6.FlutterError
            r0.setVisibility(r3)
            com.xpinc.soma.buttons.SomaButton r0 = r6.FlutterError
            br.com.xpinc.credit.component.data.model.CardButton r1 = r7.getButton()
            java.lang.String r1 = r1.getTitle()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.setText(r1)
            com.xpinc.soma.buttons.SomaButton r6 = r6.FlutterError
            br.com.xpinc.credit.component.adapter.viewholder.CardItemViewHolder$$ExternalSyntheticLambda1 r0 = new br.com.xpinc.credit.component.adapter.viewholder.CardItemViewHolder$$ExternalSyntheticLambda1
            r0.<init>()
            r6.setOnClickListener(r0)
            goto L99
        L85:
            com.xpinc.soma.buttons.SomaButton r6 = r6.FlutterError
            r8 = 8
            r6.setVisibility(r8)
            int r6 = br.com.xpinc.credit.component.adapter.viewholder.CardItemViewHolder.ColorUtilsCompanion
            int r6 = r6 + 107
            int r8 = r6 % 128
            br.com.xpinc.credit.component.adapter.viewholder.CardItemViewHolder.FlutterError = r8
            int r6 = r6 % r0
            if (r6 == 0) goto L99
            r6 = 5
            int r6 = r6 / r6
        L99:
            r5.IsEnabledMessage(r7)
            r5.ColorUtils(r7, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.component.adapter.viewholder.CardItemViewHolder.ColorUtilsCompanion(int, br.com.xpinc.credit.component.data.model.CardContract, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3):void");
    }

    private final void IsEnabledMessage(CardContract p0) {
        int i = 2 % 2;
        SomaBadgeNotification somaBadgeNotification = this.IsEnabledMessage.ColorUtils;
        if (p0.getStatusBadge() != null) {
            int i2 = ColorUtilsCompanion + 77;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            if (p0.getStatusBadge().getTitle().length() != 0) {
                somaBadgeNotification.setText(p0.getStatusBadge().getTitle());
                somaBadgeNotification.setVisibility(0);
                return;
            }
        }
        somaBadgeNotification.setVisibility(8);
        int i4 = ColorUtilsCompanion + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
    }

    private final void ColorUtils(final CardContract p0, final Function3<? super String, ? super String, ? super Integer, Unit> p1) {
        int i = 2 % 2;
        LoadingIconButton loadingIconButton = this.IsEnabledMessage.ColorUtilsCompanion;
        String downloadUrl = p0.getDownloadUrl();
        if (downloadUrl != null) {
            int i2 = FlutterError + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (downloadUrl.length() != 0 && p1 != null) {
                int i4 = ColorUtilsCompanion + 11;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                boolean zBooleanValue = false;
                loadingIconButton.setVisibility(0);
                Boolean boolIsLoading = p0.isLoading();
                if (boolIsLoading != null) {
                    int i6 = ColorUtilsCompanion + 61;
                    FlutterError = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 35 / 0;
                        zBooleanValue = boolIsLoading.booleanValue();
                    } else {
                        zBooleanValue = boolIsLoading.booleanValue();
                    }
                    int i8 = ColorUtilsCompanion + 49;
                    FlutterError = i8 % 128;
                    if (i8 % 2 != 0) {
                        int i9 = 2 % 3;
                    }
                }
                loadingIconButton.setLoading(zBooleanValue);
                loadingIconButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.component.adapter.viewholder.CardItemViewHolder$$ExternalSyntheticLambda0
                    private static int FlutterError = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i10 = 2 % 2;
                        int i11 = IsEnabledMessageCompanion + 115;
                        FlutterError = i11 % 128;
                        if (i11 % 2 == 0) {
                            CardItemViewHolder.ColorUtils(p1, p0, this, view);
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                        CardItemViewHolder.ColorUtils(p1, p0, this, view);
                        int i12 = IsEnabledMessageCompanion + 105;
                        FlutterError = i12 % 128;
                        int i13 = i12 % 2;
                    }
                });
                return;
            }
        }
        loadingIconButton.setVisibility(8);
    }

    private static final void FlutterError(Function3 function3, CardContract cardContract, CardItemViewHolder cardItemViewHolder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cardContract, "");
        Intrinsics.checkNotNullParameter(cardItemViewHolder, "");
        String downloadUrl = cardContract.getDownloadUrl();
        String subtitle = cardContract.getSubtitle();
        StringBuilder sb = new StringBuilder();
        sb.append(subtitle);
        sb.append(".pdf");
        function3.invoke(downloadUrl, sb.toString(), Integer.valueOf(cardItemViewHolder.ColorUtilsCompanion));
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(Function3 function3, CardContract cardContract, CardItemViewHolder cardItemViewHolder, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(function3, cardContract, cardItemViewHolder);
            Callback.onClick_exit();
            int i4 = FlutterError + 23;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtils(Function1 function1, CardContract cardContract, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(function1, cardContract);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            IsEnabledMessageCompanion(function1, cardContract);
            Callback.onClick_exit();
            int i4 = FlutterError + 67;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtils(Function3 function3, CardContract cardContract, CardItemViewHolder cardItemViewHolder, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function3, cardContract, cardItemViewHolder, view);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, CardContract cardContract, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, cardContract, view);
        int i4 = ColorUtilsCompanion + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
    }
}
