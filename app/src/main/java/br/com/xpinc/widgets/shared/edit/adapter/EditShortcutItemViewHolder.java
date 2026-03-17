package br.com.xpinc.widgets.shared.edit.adapter;

import android.widget.ImageView;
import android.widget.LinearLayout;
import br.com.xpinc.widgets.shared.R;
import br.com.xpinc.widgets.shared.databinding.ItemEditBinding;
import br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO;
import com.xpinc.soma.cells.SomaCellDraggable;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0014\u001a\u0006*\u00020\u00110\u00118CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013R\u001c\u0010\f\u001a\u00020\u00158\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\n\u0010\u0017"}, d2 = {"Lbr/com/xpinc/widgets/shared/edit/adapter/EditShortcutItemViewHolder;", "Lbr/com/xpinc/widgets/shared/edit/adapter/EditItemViewHolder;", "Lbr/com/xpinc/widgets/shared/databinding/ItemEditBinding;", "p0", "Lbr/com/xpinc/widgets/shared/edit/adapter/EditShortcutItemViewHolder$OnEditShortcutCheckCallback;", "p1", "<init>", "(Lbr/com/xpinc/widgets/shared/databinding/ItemEditBinding;Lbr/com/xpinc/widgets/shared/edit/adapter/EditShortcutItemViewHolder$OnEditShortcutCheckCallback;)V", "Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/widgets/shared/databinding/ItemEditBinding;", "IsEnabledMessage", "Lbr/com/xpinc/widgets/shared/edit/adapter/EditShortcutItemViewHolder$OnEditShortcutCheckCallback;", "FlutterError", "Landroid/widget/ImageView;", "Lkotlin/Lazy;", "()Landroid/widget/ImageView;", "ColorUtils", "", "Z", "()Z", "OnEditShortcutCheckCallback"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditShortcutItemViewHolder extends EditItemViewHolder {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final OnEditShortcutCheckCallback FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ItemEditBinding IsEnabledMessage;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/widgets/shared/edit/adapter/EditShortcutItemViewHolder$OnEditShortcutCheckCallback;", "", "", "p0", "", "p1", "", "IsEnabledMessageCompanion", "(ZI)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnEditShortcutCheckCallback {
        void IsEnabledMessageCompanion(boolean p0, int p1);
    }

    public static final /* synthetic */ OnEditShortcutCheckCallback IsEnabledMessageCompanion(EditShortcutItemViewHolder editShortcutItemViewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        OnEditShortcutCheckCallback onEditShortcutCheckCallback = editShortcutItemViewHolder.FlutterError;
        int i5 = i2 + 105;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 19 / 0;
        }
        return onEditShortcutCheckCallback;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EditShortcutItemViewHolder(ItemEditBinding itemEditBinding, OnEditShortcutCheckCallback onEditShortcutCheckCallback) {
        Intrinsics.checkNotNullParameter(itemEditBinding, "");
        Intrinsics.checkNotNullParameter(onEditShortcutCheckCallback, "");
        LinearLayout linearLayoutIsEnabledMessage = itemEditBinding.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(linearLayoutIsEnabledMessage, "");
        super(linearLayoutIsEnabledMessage);
        this.IsEnabledMessage = itemEditBinding;
        this.FlutterError = onEditShortcutCheckCallback;
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                ImageView imageViewFlutterError = EditShortcutItemViewHolder.FlutterError(this.ColorUtils);
                int i4 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return imageViewFlutterError;
            }
        });
    }

    private final ImageView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ImageView imageView = (ImageView) this.ColorUtils.getValue();
        int i4 = ToggleMessageCompanion + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return imageView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final ImageView ColorUtilsCompanion(EditShortcutItemViewHolder editShortcutItemViewHolder) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(editShortcutItemViewHolder, "");
            return (ImageView) editShortcutItemViewHolder.IsEnabledMessage.IsEnabledMessage().findViewById(R.id.ColorUtilsCompanion);
        }
        Intrinsics.checkNotNullParameter(editShortcutItemViewHolder, "");
        throw null;
    }

    @Override // br.com.xpinc.widgets.shared.edit.adapter.EditItemViewHolder
    public final void ColorUtilsCompanion(final EditItemVO p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final SomaCellDraggable somaCellDraggable = this.IsEnabledMessage.IsEnabledMessageCompanion;
        somaCellDraggable.setCheckedListener(null);
        somaCellDraggable.setText(p0.getTitle());
        somaCellDraggable.setDragType(0);
        somaCellDraggable.setChecked(p0.isIncluded());
        this.IsEnabledMessageCompanion = somaCellDraggable.getIsChecked();
        if (somaCellDraggable.getIsChecked()) {
            ImageView imageViewIsEnabledMessage = IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(imageViewIsEnabledMessage, "");
            ViewExtentionKt.FlutterError(imageViewIsEnabledMessage);
            int i4 = ColorUtils + 113;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 / 3;
            }
        } else {
            ImageView imageViewIsEnabledMessage2 = IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(imageViewIsEnabledMessage2, "");
            ViewExtentionKt.IsEnabledMessageCompanion(imageViewIsEnabledMessage2);
            int i6 = ColorUtils + 81;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        somaCellDraggable.setCheckedListener(new SomaCellDraggable.OnCheckedListener() { // from class: br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder$bind$1$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
            @Override // com.xpinc.soma.cells.SomaCellDraggable.OnCheckedListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void ColorUtilsCompanion(com.xpinc.soma.cells.SomaCellDraggable r5, boolean r6) {
                /*
                    r4 = this;
                    r0 = 2
                    int r1 = r0 % r0
                    int r1 = br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder$bind$1$1.ColorUtilsCompanion
                    int r1 = r1 + 11
                    int r2 = r1 % 128
                    br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder$bind$1$1.IsEnabledMessageCompanion = r2
                    int r1 = r1 % r0
                    java.lang.String r2 = ""
                    r3 = 1
                    if (r1 == 0) goto L22
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                    br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO r5 = r1
                    boolean r5 = r5.isFixed()
                    r1 = 84
                    int r1 = r1 / 0
                    r5 = r5 ^ r3
                    if (r5 == 0) goto L2e
                    goto L36
                L22:
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                    br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO r5 = r1
                    boolean r5 = r5.isFixed()
                    r5 = r5 ^ r3
                    if (r5 == r3) goto L36
                L2e:
                    com.xpinc.soma.cells.SomaCellDraggable r5 = r2
                    r1 = r6 ^ 1
                    r5.setChecked(r1)
                    goto L4a
                L36:
                    com.xpinc.soma.cells.SomaCellDraggable r5 = r2
                    r1 = 0
                    r5.setCheckedListener(r1)
                    br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO r5 = r1
                    r5.setIncluded(r6)
                    int r5 = br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder$bind$1$1.ColorUtilsCompanion
                    int r5 = r5 + 55
                    int r1 = r5 % 128
                    br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder$bind$1$1.IsEnabledMessageCompanion = r1
                    int r5 = r5 % r0
                L4a:
                    br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder r5 = r3
                    br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder$OnEditShortcutCheckCallback r5 = br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder.IsEnabledMessageCompanion(r5)
                    br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder r1 = r3
                    int r1 = r1.getAdapterPosition()
                    r5.IsEnabledMessageCompanion(r6, r1)
                    int r5 = br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder$bind$1$1.ColorUtilsCompanion
                    int r5 = r5 + 125
                    int r6 = r5 % 128
                    br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder$bind$1$1.IsEnabledMessageCompanion = r6
                    int r5 = r5 % r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder$bind$1$1.ColorUtilsCompanion(com.xpinc.soma.cells.SomaCellDraggable, boolean):void");
            }
        });
    }

    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.IsEnabledMessageCompanion;
        int i5 = i2 + 77;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ ImageView FlutterError(EditShortcutItemViewHolder editShortcutItemViewHolder) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(editShortcutItemViewHolder);
        }
        ColorUtilsCompanion(editShortcutItemViewHolder);
        throw null;
    }
}
