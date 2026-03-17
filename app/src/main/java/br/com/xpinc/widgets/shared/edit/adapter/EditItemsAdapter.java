package br.com.xpinc.widgets.shared.edit.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xpinc.widgets.shared.R;
import br.com.xpinc.widgets.shared.databinding.ItemEditBinding;
import br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder;
import br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserContentController;
import com.xpinc.soma.cells.draggable.ItemTouchHelperListener;
import com.xpinc.soma.typography.SomaTextView;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001&J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\tJ\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\b\u0010\u0016J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0011\u0010\u0016J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\b\u0010\u0017J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\b\u0010\u0019J\u0017\u0010\u0013\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0013\u0010\u001aJ\u0017\u0010\r\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\r\u0010\u001aJ\u0017\u0010\r\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u001cR \u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR%\u0010\u0013\u001a\u0013\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b!\u0012\u0004\u0012\u00020\u00070 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150\u001e8\u0006@FX\u0086\f¢\u0006\u0006\n\u0004\b\r\u0010#R\u0016\u0010\b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%"}, d2 = {"Lbr/com/xpinc/widgets/shared/edit/adapter/EditItemsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/widgets/shared/edit/adapter/EditItemViewHolder;", "Lcom/xpinc/soma/cells/draggable/ItemTouchHelperListener;", "", "p0", "p1", "", "ColorUtilsCompanion", "(II)V", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;I)Lbr/com/xpinc/widgets/shared/edit/adapter/EditItemViewHolder;", "getItemCount", "()I", "IsEnabledMessage", "(Lbr/com/xpinc/widgets/shared/edit/adapter/EditItemViewHolder;I)V", "ColorUtils", "()V", "Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;", "(Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;)V", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/widgets/shared/edit/adapter/EditItemViewHolder;", "", "(IZ)V", "(Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;)Z", "Lbr/com/xpinc/widgets/shared/edit/adapter/EditLabelViewHolder;", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/widgets/shared/edit/adapter/EditLabelViewHolder;", "Landroidx/lifecycle/MutableLiveData;", "", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "Lkotlin/jvm/functions/Function1;", "Ljava/util/List;", "FlutterError", "I", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditItemsAdapter extends RecyclerView.Adapter<EditItemViewHolder> implements ItemTouchHelperListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;
    private final Function1<Integer, Unit> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<EditItemVO, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ColorUtilsCompanion;
    private final MutableLiveData<List<EditItemVO>> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public List<EditItemVO> FlutterError;

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i5)) | i9 | (~(i8 | i5));
        int i11 = ~i5;
        int i12 = (~(i8 | i11)) | i9;
        int i13 = (~(i11 | i7)) | i3;
        int i14 = i6 + i3 + i4 + ((-700610695) * i) + ((-1151578525) * i2);
        int i15 = i14 * i14;
        int i16 = (1165304685 * i6) + 1030029312 + ((-1366800679) * i3) + (i10 * (-1762861932)) + (i12 * (-1762861932)) + ((-1762861932) * i13) + ((-597557248) * i4) + ((-665714688) * i) + (367394816 * i2) + (374145024 * i15);
        int i17 = ((i6 * 323709325) - 650539883) + (i3 * 323709049) + (i10 * 276) + (i12 * 276) + (i13 * 276) + (i4 * 323709601) + (i * (-499299047)) + (i2 * 1568885315) + (i15 * (-395509760));
        int i18 = i16 + (i17 * i17 * (-772603904));
        if (i18 != 1) {
            return i18 != 2 ? FlutterError(objArr) : ColorUtils(objArr);
        }
        EditItemsAdapter editItemsAdapter = (EditItemsAdapter) objArr[0];
        EditItemVO editItemVO = (EditItemVO) objArr[1];
        int i19 = 2 % 2;
        int i20 = WakelockPlusApi + 29;
        ToggleMessageCompanion = i20 % 128;
        int i21 = i20 % 2;
        editItemsAdapter.FlutterError.remove(editItemVO);
        editItemsAdapter.FlutterError.add(editItemsAdapter.ColorUtilsCompanion, editItemVO);
        editItemsAdapter.IsEnabledMessage.setValue(editItemsAdapter.FlutterError);
        editItemsAdapter.ColorUtils();
        int i22 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i22 % 128;
        int i23 = i22 % 2;
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        EditItemsAdapter editItemsAdapter = (EditItemsAdapter) objArr[0];
        ViewGroup viewGroup = (ViewGroup) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        EditItemViewHolder editItemViewHolderIsEnabledMessageCompanion = editItemsAdapter.IsEnabledMessageCompanion(viewGroup, iIntValue);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 99;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return editItemViewHolderIsEnabledMessageCompanion;
    }

    public static final /* synthetic */ void FlutterError(EditItemsAdapter editItemsAdapter, int i, boolean z) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 21;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        editItemsAdapter.ColorUtilsCompanion(i, z);
        if (i4 != 0) {
            int i5 = 25 / 0;
        }
        int i6 = ToggleMessageCompanion + 113;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 85;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessage((EditItemViewHolder) viewHolder, i);
        int i5 = ToggleMessageCompanion + 37;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    @Override // com.xpinc.soma.cells.draggable.ItemTouchHelperListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(int r9, int r10) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.WakelockPlusApi
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r9 < 0) goto Lb2
            int r2 = r2 + 9
            int r1 = r2 % 128
            br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.WakelockPlusApi = r1
            int r2 = r2 % r0
            if (r2 != 0) goto Lad
            if (r10 < 0) goto Lb2
            java.util.List<br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO> r1 = r8.FlutterError
            java.lang.Object r1 = r1.get(r9)
            br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO r1 = (br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO) r1
            java.util.List<br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO> r2 = r8.FlutterError
            java.lang.Object r2 = r2.get(r10)
            br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO r2 = (br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO) r2
            boolean r3 = r2.isFixed()
            r4 = 0
            r5 = 1
            if (r3 == r5) goto L32
            goto L4e
        L32:
            int r3 = br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.WakelockPlusApi
            r6 = 25
            int r3 = r3 + r6
            int r7 = r3 % 128
            br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.ToggleMessageCompanion = r7
            int r3 = r3 % r0
            if (r3 != 0) goto L45
            int r3 = r2.getId()
            if (r3 == r6) goto L4e
            goto L4c
        L45:
            int r3 = r2.getId()
            r6 = -2
            if (r3 == r6) goto L4e
        L4c:
            r3 = r4
            goto L58
        L4e:
            int r3 = br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.ToggleMessageCompanion
            int r3 = r3 + 19
            int r6 = r3 % 128
            br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.WakelockPlusApi = r6
            int r3 = r3 % r0
            r3 = r5
        L58:
            boolean r6 = r1.isFixed()
            if (r6 == r5) goto L9b
            int r6 = r8.getItemViewType(r9)
            if (r6 != 0) goto L9b
            int r6 = br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.ToggleMessageCompanion
            int r6 = r6 + 13
            int r7 = r6 % 128
            br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.WakelockPlusApi = r7
            int r6 = r6 % r0
            if (r10 >= r9) goto L77
            int r6 = r8.ColorUtilsCompanion
            if (r10 > r6) goto L77
            r1.setIncluded(r5)
            goto L80
        L77:
            if (r10 <= r9) goto L80
            int r5 = r8.ColorUtilsCompanion
            if (r10 < r5) goto L80
            r1.setIncluded(r4)
        L80:
            if (r3 == 0) goto Lb2
            int r2 = r2.getId()
            r3 = -1
            if (r2 == r3) goto Lb2
            int r2 = br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.ToggleMessageCompanion
            int r2 = r2 + 125
            int r3 = r2 % 128
            br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.WakelockPlusApi = r3
            int r2 = r2 % r0
            r8.ColorUtils(r9, r10)
            kotlin.jvm.functions.Function1<br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO, kotlin.Unit> r9 = r8.IsEnabledMessageCompanion
            r9.invoke(r1)
            return
        L9b:
            boolean r9 = IsEnabledMessageCompanion(r1)
            if (r9 == 0) goto Lb2
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r9 = r8.ColorUtils
            int r10 = br.com.xpinc.widgets.shared.R.string.IsEnabledMessage
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r9.invoke(r10)
            goto Lb2
        Lad:
            r9 = 0
            r9.hashCode()
            throw r9
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.ColorUtilsCompanion(int, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int i = 2 % 2;
        if (this.FlutterError.get(p0).getId() >= 0) {
            int i2 = WakelockPlusApi + 93;
            ToggleMessageCompanion = i2 % 128;
            return i2 % 2 == 0 ? 1 : 0;
        }
        int i3 = WakelockPlusApi + 117;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private br.com.xpinc.widgets.shared.edit.adapter.EditItemViewHolder IsEnabledMessageCompanion(android.view.ViewGroup r4, int r5) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.WakelockPlusApi
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r1 = 40
            int r1 = r1 / 0
            if (r5 != 0) goto L2d
            goto L1f
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            if (r5 != 0) goto L2d
        L1f:
            int r5 = br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.WakelockPlusApi
            int r5 = r5 + 67
            int r1 = r5 % 128
            br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.ToggleMessageCompanion = r1
            int r5 = r5 % r0
            br.com.xpinc.widgets.shared.edit.adapter.EditItemViewHolder r4 = r3.ColorUtilsCompanion(r4)
            goto L33
        L2d:
            br.com.xpinc.widgets.shared.edit.adapter.EditLabelViewHolder r4 = IsEnabledMessageCompanion(r4)
            br.com.xpinc.widgets.shared.edit.adapter.EditItemViewHolder r4 = (br.com.xpinc.widgets.shared.edit.adapter.EditItemViewHolder) r4
        L33:
            int r5 = br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.WakelockPlusApi
            int r5 = r5 + 63
            int r1 = r5 % 128
            br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.ToggleMessageCompanion = r1
            int r5 = r5 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter.IsEnabledMessageCompanion(android.view.ViewGroup, int):br.com.xpinc.widgets.shared.edit.adapter.EditItemViewHolder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError.size();
        }
        int i3 = 72 / 0;
        return this.FlutterError.size();
    }

    private void IsEnabledMessage(EditItemViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtilsCompanion(this.FlutterError.get(p1));
        int i4 = ToggleMessageCompanion + 5;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(int p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Collections.swap(this.FlutterError, p0, p1);
            this.IsEnabledMessage.setValue(this.FlutterError);
            ColorUtils();
            notifyItemMoved(p0, p1);
            int i3 = 56 / 0;
        } else {
            Collections.swap(this.FlutterError, p0, p1);
            this.IsEnabledMessage.setValue(this.FlutterError);
            ColorUtils();
            notifyItemMoved(p0, p1);
        }
        int i4 = WakelockPlusApi + 121;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void ColorUtils() {
        Object next;
        int index;
        int i = 2 % 2;
        Iterator it = CollectionsKt.withIndex(this.FlutterError).iterator();
        while (true) {
            if (it.hasNext()) {
                int i2 = WakelockPlusApi + 117;
                ToggleMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                next = it.next();
                if (((EditItemVO) ((IndexedValue) next).getValue()).getId() == -2) {
                    int i4 = ToggleMessageCompanion + 23;
                    WakelockPlusApi = i4 % 128;
                    int i5 = i4 % 2;
                    break;
                }
            } else {
                int i6 = WakelockPlusApi + 101;
                ToggleMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 5 / 5;
                }
                next = null;
            }
        }
        IndexedValue indexedValue = (IndexedValue) next;
        if (indexedValue != null) {
            int i8 = WakelockPlusApi + 97;
            ToggleMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            index = indexedValue.getIndex();
        } else {
            int i10 = ToggleMessageCompanion + 1;
            WakelockPlusApi = i10 % 128;
            int i11 = i10 % 2;
            index = 0;
        }
        this.ColorUtilsCompanion = index;
    }

    private final void ColorUtilsCompanion(EditItemVO p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.remove(p0);
        this.FlutterError.add(p0);
        this.IsEnabledMessage.setValue(this.FlutterError);
        ColorUtils();
        int i4 = WakelockPlusApi + 75;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
    }

    private final EditItemViewHolder ColorUtilsCompanion(ViewGroup p0) {
        int i = 2 % 2;
        ItemEditBinding itemEditBindingFlutterError = ItemEditBinding.FlutterError(LayoutInflater.from(p0.getContext()));
        Intrinsics.checkNotNullExpressionValue(itemEditBindingFlutterError, "");
        EditShortcutItemViewHolder editShortcutItemViewHolder = new EditShortcutItemViewHolder(itemEditBindingFlutterError, new EditShortcutItemViewHolder.OnEditShortcutCheckCallback() { // from class: br.com.xpinc.widgets.shared.edit.adapter.EditItemsAdapter$createEditItemViewHolder$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder.OnEditShortcutCheckCallback
            public final void IsEnabledMessageCompanion(boolean p02, int p1) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 39;
                ColorUtilsCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    EditItemsAdapter.FlutterError(this.ColorUtils, p1, p02);
                    obj.hashCode();
                    throw null;
                }
                EditItemsAdapter.FlutterError(this.ColorUtils, p1, p02);
                int i4 = ColorUtilsCompanion + 69;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        int i2 = WakelockPlusApi + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return editShortcutItemViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(int p0, boolean p1) {
        int i = 2 % 2;
        EditItemVO editItemVO = this.FlutterError.get(p0);
        if (IsEnabledMessageCompanion(editItemVO)) {
            int i2 = ToggleMessageCompanion + 39;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtils.invoke(Integer.valueOf(R.string.IsEnabledMessage));
            return;
        }
        if (((Boolean) FlutterError(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{editItemVO}, -1465620502, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), 1465620504)).booleanValue()) {
            this.ColorUtils.invoke(Integer.valueOf(R.string.FlutterError));
            return;
        }
        if (!p1) {
            ColorUtilsCompanion(editItemVO);
            this.IsEnabledMessageCompanion.invoke(editItemVO);
            return;
        }
        FlutterError(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this, editItemVO}, -1485595492, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), 1485595493);
        this.IsEnabledMessageCompanion.invoke(editItemVO);
        int i4 = WakelockPlusApi + 33;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 12 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        boolean z = false;
        EditItemVO editItemVO = (EditItemVO) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            editItemVO.isFixed();
            obj.hashCode();
            throw null;
        }
        if (!(!editItemVO.isFixed()) && editItemVO.getId() == 0) {
            int i3 = WakelockPlusApi + 45;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        }
        int i5 = ToggleMessageCompanion + 123;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return Boolean.valueOf(z);
        }
        obj.hashCode();
        throw null;
    }

    private static boolean IsEnabledMessageCompanion(EditItemVO p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            p0.isFixed();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!p0.isFixed() || p0.getId() < 0 || p0.getId() == 0) {
            return false;
        }
        int i3 = ToggleMessageCompanion + 27;
        WakelockPlusApi = i3 % 128;
        return i3 % 2 == 0;
    }

    private static EditLabelViewHolder IsEnabledMessageCompanion(ViewGroup p0) {
        int i = 2 % 2;
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaTextView somaTextView = new SomaTextView(context, null, 0, 6, null);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        marginLayoutParams.setMarginStart((int) p0.getContext().getResources().getDimension(R.dimen.FlutterError));
        marginLayoutParams.bottomMargin = (int) p0.getContext().getResources().getDimension(R.dimen.FlutterError);
        marginLayoutParams.topMargin = (int) p0.getContext().getResources().getDimension(R.dimen.IsEnabledMessageCompanion);
        somaTextView.setLayoutParams(marginLayoutParams);
        somaTextView.setTextSize(2, 16.0f);
        somaTextView.setTypeface(somaTextView.getTypeface(), 1);
        EditLabelViewHolder editLabelViewHolder = new EditLabelViewHolder(somaTextView);
        int i2 = ToggleMessageCompanion + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return editLabelViewHolder;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/widgets/shared/edit/adapter/EditItemsAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) FlutterError(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this, viewGroup, Integer.valueOf(i)}, 1309358030, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), -1309358030);
    }

    private final void IsEnabledMessage(EditItemVO p0) {
        FlutterError(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this, p0}, -1485595492, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), 1485595493);
    }

    private static boolean ColorUtils(EditItemVO p0) {
        return ((Boolean) FlutterError(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{p0}, -1465620502, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), 1465620504)).booleanValue();
    }

    static {
        int i = ToggleMessage + 29;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 79 / 0;
        }
    }
}
