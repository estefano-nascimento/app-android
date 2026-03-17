package br.com.xpinc.preferencecenter.channels.presentation.viewholders;

import android.view.View;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterBellBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/SelectAllViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter$ChannelsViewHolder;", "Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterBellBinding;", "p0", "Lkotlin/Function1;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "p1", "<init>", "(Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterBellBinding;Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;)V", "Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterBellBinding;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectAllViewHolder extends PreferenceCenterChannelsAdapter.ChannelsViewHolder {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final ItemPreferenceCenterBellBinding ColorUtils;
    private final Function1<PreferenceCenterDataVO, Unit> IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public SelectAllViewHolder(ItemPreferenceCenterBellBinding itemPreferenceCenterBellBinding, Function1<? super PreferenceCenterDataVO, Unit> function1) {
        Intrinsics.checkNotNullParameter(itemPreferenceCenterBellBinding, "");
        Intrinsics.checkNotNullParameter(function1, "");
        View root = itemPreferenceCenterBellBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        super(root);
        this.ColorUtils = itemPreferenceCenterBellBinding;
        this.IsEnabledMessage = function1;
    }

    private static final void ColorUtilsCompanion(SelectAllViewHolder selectAllViewHolder, PreferenceCenterDataVO preferenceCenterDataVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(selectAllViewHolder, "");
            Intrinsics.checkNotNullParameter(preferenceCenterDataVO, "");
            selectAllViewHolder.IsEnabledMessage.invoke(preferenceCenterDataVO);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(selectAllViewHolder, "");
        Intrinsics.checkNotNullParameter(preferenceCenterDataVO, "");
        selectAllViewHolder.IsEnabledMessage.invoke(preferenceCenterDataVO);
        int i3 = FlutterError + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    @Override // br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter.ChannelsViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(final br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.preferencecenter.channels.presentation.viewholders.SelectAllViewHolder.IsEnabledMessageCompanion
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.channels.presentation.viewholders.SelectAllViewHolder.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            boolean r2 = r7 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelSelectAll
            if (r2 == 0) goto L19
            r2 = r7
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO$ChannelSelectAll r2 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelSelectAll) r2
            goto L1a
        L19:
            r2 = 0
        L1a:
            if (r2 == 0) goto Lb3
            int r3 = br.com.xpinc.preferencecenter.channels.presentation.viewholders.SelectAllViewHolder.FlutterError
            int r3 = r3 + 11
            int r4 = r3 % 128
            br.com.xpinc.preferencecenter.channels.presentation.viewholders.SelectAllViewHolder.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L3f
            br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterBellBinding r3 = r6.ColorUtils
            com.xpinc.soma.typography.SomaTextView r3 = r3.ColorUtils
            java.lang.String r4 = r2.getTitle()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r3.setText(r4)
            boolean r3 = r2.isEnabled()
            r4 = 30
            int r4 = r4 / 0
            if (r3 == 0) goto L55
            goto L52
        L3f:
            br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterBellBinding r3 = r6.ColorUtils
            com.xpinc.soma.typography.SomaTextView r3 = r3.ColorUtils
            java.lang.String r4 = r2.getTitle()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r3.setText(r4)
            boolean r3 = r2.isEnabled()
            if (r3 == 0) goto L55
        L52:
            int r3 = br.com.xpinc.preferencecenter.R.drawable.FlutterError
            goto L57
        L55:
            int r3 = br.com.xpinc.preferencecenter.R.drawable.IsEnabledMessageCompanion
        L57:
            br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterBellBinding r4 = r6.ColorUtils
            android.widget.ImageView r4 = r4.IsEnabledMessage
            br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterBellBinding r5 = r6.ColorUtils
            android.view.View r5 = r5.getRoot()
            android.content.Context r5 = r5.getContext()
            android.graphics.drawable.Drawable r3 = androidx.core.content.ContextCompat.getDrawable(r5, r3)
            r4.setImageDrawable(r3)
            br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterBellBinding r3 = r6.ColorUtils
            com.xpinc.soma.toggles.SomaCheckBox r3 = r3.IsEnabledMessageCompanion
            boolean r4 = r2.isEnabled()
            r3.setChecked(r4)
            java.lang.String r3 = r2.getDescription()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            if (r3 == 0) goto La7
            int r3 = r3.length()
            if (r3 == 0) goto La7
            int r3 = br.com.xpinc.preferencecenter.channels.presentation.viewholders.SelectAllViewHolder.FlutterError
            int r3 = r3 + 25
            int r4 = r3 % 128
            br.com.xpinc.preferencecenter.channels.presentation.viewholders.SelectAllViewHolder.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterBellBinding r0 = r6.ColorUtils
            com.xpinc.soma.typography.SomaTextView r0 = r0.ColorUtilsCompanion
            java.lang.String r2 = r2.getDescription()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r0.setText(r2)
            br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterBellBinding r0 = r6.ColorUtils
            com.xpinc.soma.typography.SomaTextView r0 = r0.ColorUtilsCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r0)
        La7:
            br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterBellBinding r0 = r6.ColorUtils
            com.xpinc.soma.toggles.SomaCheckBox r0 = r0.IsEnabledMessageCompanion
            br.com.xpinc.preferencecenter.channels.presentation.viewholders.SelectAllViewHolder$$ExternalSyntheticLambda0 r1 = new br.com.xpinc.preferencecenter.channels.presentation.viewholders.SelectAllViewHolder$$ExternalSyntheticLambda0
            r1.<init>()
            r0.setOnClickListener(r1)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.presentation.viewholders.SelectAllViewHolder.ColorUtils(br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO):void");
    }

    private static /* synthetic */ void IsEnabledMessage(SelectAllViewHolder selectAllViewHolder, PreferenceCenterDataVO preferenceCenterDataVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(selectAllViewHolder, preferenceCenterDataVO);
            Callback.onClick_exit();
            int i4 = FlutterError + 77;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void FlutterError(SelectAllViewHolder selectAllViewHolder, PreferenceCenterDataVO preferenceCenterDataVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(selectAllViewHolder, preferenceCenterDataVO, view);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
