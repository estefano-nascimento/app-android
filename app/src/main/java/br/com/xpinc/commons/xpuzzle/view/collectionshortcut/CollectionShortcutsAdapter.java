package br.com.xpinc.commons.xpuzzle.view.collectionshortcut;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.view.util.ContextExtKt;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import com.xpinc.soma.shortcuts.lg.SomaShortcutLG;
import com.xpinc.soma.shortcuts.lg.SomaShortcutLGVO;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB-\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0013R\"\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R0\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@GX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/CollectionShortcutsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/CollectionsShortcutViewHolder;", "", "Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/ShortcutItem;", "p0", "Lkotlin/Function1;", "", "p1", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "ColorUtils", "(Landroid/view/ViewGroup;I)Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/CollectionsShortcutViewHolder;", "getItemCount", "()I", "(Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/CollectionsShortcutViewHolder;I)V", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "ColorUtilsCompanion", "Ljava/util/List;", "FlutterError", "(Ljava/util/List;)V", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollectionShortcutsAdapter extends RecyclerView.Adapter<CollectionsShortcutViewHolder> {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private List<ShortcutItem> IsEnabledMessage;
    private final Function1<ShortcutItem, Unit> IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i3) | i | i2);
        int i8 = i3 | i | i2;
        int i9 = (~((~i) | (~i2))) | i7;
        int i10 = i + i2 + i5 + (1512347918 * i6) + (2033855975 * i4);
        int i11 = i10 * i10;
        int i12 = ((i * 1295388527) - 26148864) + (1295388527 * i2) + (2139102940 * i7) + (i8 * 1077932178) + (1077932178 * i9) + ((-1921646592) * i5) + (1114898432 * i6) + (1668939776 * i4) + (346619904 * i11);
        int i13 = ((i * 1848112433) - 751391395) + (i2 * 1848112433) + (i7 * (-92)) + (i8 * 46) + (i9 * 46) + (i5 * 1848112479) + (i6 * (-818859470)) + (i4 * (-357164103)) + (i11 * 1740046336);
        return i12 + ((i13 * i13) * 1721171968) != 1 ? FlutterError(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CollectionShortcutsAdapter(List list, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 29;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            list = CollectionsKt.emptyList();
            int i4 = IsEnabledMessage + 55;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        }
        this(list, function1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((CollectionsShortcutViewHolder) viewHolder, i);
        if (i4 != 0) {
            int i5 = 93 / 0;
        }
        int i6 = IsEnabledMessage + 11;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 34 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        CollectionsShortcutViewHolder collectionsShortcutViewHolderColorUtils = ColorUtils(viewGroup, i);
        int i5 = IsEnabledMessage + 31;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return collectionsShortcutViewHolderColorUtils;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private CollectionShortcutsAdapter(List<ShortcutItem> list, Function1<? super ShortcutItem, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
        this.IsEnabledMessage = list;
    }

    public final void FlutterError(List<ShortcutItem> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage = list;
        notifyDataSetChanged();
        int i4 = ColorUtils + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return Intrinsics.areEqual(this.IsEnabledMessage.get(p0).ToggleMessage(), Boolean.TRUE) ? 1 : 0;
        }
        Intrinsics.areEqual(this.IsEnabledMessage.get(p0).ToggleMessage(), Boolean.TRUE);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003e, code lost:
    
        r1 = r11.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0056, code lost:
    
        return new br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionsShortcutViewHolder(new com.xpinc.soma.shortcuts.lg.SomaShortcutLG(r1, null, 0, br.com.xpinc.commons.xpuzzle.view.R.style.IsEnabledMessageCompanion, 6, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r12 == 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (r12 == 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        r5 = r11.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "");
        r12 = new br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionsShortcutViewHolder(new com.xpinc.soma.shortcuts.lg.SomaShortcutLG(r5, null, 0, br.com.xpinc.commons.xpuzzle.view.R.style.IsEnabledMessage, 6, null));
        r11 = br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsAdapter.ColorUtils + 89;
        br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsAdapter.IsEnabledMessage = r11 % 128;
        r11 = r11 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionsShortcutViewHolder ColorUtils(android.view.ViewGroup r11, int r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsAdapter.IsEnabledMessage
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsAdapter.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            if (r1 == 0) goto L17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            if (r12 != r2) goto L3e
            goto L1c
        L17:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            if (r12 != r2) goto L3e
        L1c:
            android.content.Context r5 = r11.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            com.xpinc.soma.shortcuts.lg.SomaShortcutLG r11 = new com.xpinc.soma.shortcuts.lg.SomaShortcutLG
            r6 = 0
            r7 = 0
            int r8 = br.com.xpinc.commons.xpuzzle.view.R.style.IsEnabledMessage
            r9 = 6
            r10 = 0
            r4 = r11
            r4.<init>(r5, r6, r7, r8, r9, r10)
            br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionsShortcutViewHolder r12 = new br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionsShortcutViewHolder
            r12.<init>(r11)
            int r11 = br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsAdapter.ColorUtils
            int r11 = r11 + 89
            int r1 = r11 % 128
            br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsAdapter.IsEnabledMessage = r1
            int r11 = r11 % r0
            goto L56
        L3e:
            android.content.Context r1 = r11.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            com.xpinc.soma.shortcuts.lg.SomaShortcutLG r11 = new com.xpinc.soma.shortcuts.lg.SomaShortcutLG
            r2 = 0
            r3 = 0
            int r4 = br.com.xpinc.commons.xpuzzle.view.R.style.IsEnabledMessageCompanion
            r5 = 6
            r6 = 0
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionsShortcutViewHolder r12 = new br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionsShortcutViewHolder
            r12.<init>(r11)
        L56:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsAdapter.ColorUtils(android.view.ViewGroup, int):br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionsShortcutViewHolder");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CollectionShortcutsAdapter collectionShortcutsAdapter = (CollectionShortcutsAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int size = collectionShortcutsAdapter.IsEnabledMessage.size();
        int i4 = IsEnabledMessage + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return Integer.valueOf(size);
    }

    private void ColorUtils(CollectionsShortcutViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(p0, "");
        final ShortcutItem shortcutItem = this.IsEnabledMessage.get(p1);
        SomaShortcutLG somaShortcutLGIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
        if (Intrinsics.areEqual(shortcutItem.WakelockPlusApiCompanion(), Boolean.TRUE)) {
            somaShortcutLGIsEnabledMessageCompanion.setCurrentState(StateComponent.State.WakelockPlusApi);
            return;
        }
        somaShortcutLGIsEnabledMessageCompanion.setCurrentState(StateComponent.State.ColorUtilsCompanion);
        String strIsEnabledMessage = shortcutItem.IsEnabledMessage();
        Context context = somaShortcutLGIsEnabledMessageCompanion.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        String strFlutterError = shortcutItem.FlutterError();
        String string = null;
        if (strFlutterError == null) {
            int i4 = ColorUtils + 101;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } else {
            str = strFlutterError;
        }
        int iColorUtils = ContextExtKt.ColorUtils(context, str);
        Integer numColorUtilsCompanion = shortcutItem.ColorUtilsCompanion();
        if (numColorUtilsCompanion != null) {
            int i5 = IsEnabledMessage + 71;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            if (numColorUtilsCompanion.intValue() == 0) {
                int i7 = ColorUtils + 39;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 55 / 0;
                }
                numColorUtilsCompanion = null;
            }
        }
        if (numColorUtilsCompanion != null) {
            string = numColorUtilsCompanion.toString();
            int i9 = IsEnabledMessage + 93;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
        }
        somaShortcutLGIsEnabledMessageCompanion.setShortcutLGVO(new SomaShortcutLGVO(strIsEnabledMessage, Integer.valueOf(iColorUtils), string));
        somaShortcutLGIsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsAdapter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = 2 % 2;
                int i12 = ColorUtilsCompanion + 119;
                FlutterError = i12 % 128;
                int i13 = i12 % 2;
                CollectionShortcutsAdapter.IsEnabledMessage(this.ColorUtils, shortcutItem, view);
                int i14 = ColorUtilsCompanion + 11;
                FlutterError = i14 % 128;
                int i15 = i14 % 2;
            }
        });
    }

    private static final void ColorUtilsCompanion(CollectionShortcutsAdapter collectionShortcutsAdapter, ShortcutItem shortcutItem) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(collectionShortcutsAdapter, "");
            Intrinsics.checkNotNullParameter(shortcutItem, "");
            collectionShortcutsAdapter.IsEnabledMessageCompanion.invoke(shortcutItem);
            int i3 = 76 / 0;
        } else {
            Intrinsics.checkNotNullParameter(collectionShortcutsAdapter, "");
            Intrinsics.checkNotNullParameter(shortcutItem, "");
            collectionShortcutsAdapter.IsEnabledMessageCompanion.invoke(shortcutItem);
        }
        int i4 = IsEnabledMessage + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/CollectionShortcutsAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CollectionShortcutsAdapter collectionShortcutsAdapter = (CollectionShortcutsAdapter) objArr[0];
        ShortcutItem shortcutItem = (ShortcutItem) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(collectionShortcutsAdapter, shortcutItem);
                Callback.onClick_exit();
                return null;
            }
            ColorUtilsCompanion(collectionShortcutsAdapter, shortcutItem);
            Callback.onClick_exit();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((Integer) ColorUtilsCompanion(-65116850, new Object[]{this}, 65116850, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage())).intValue();
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 13;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(CollectionShortcutsAdapter collectionShortcutsAdapter, ShortcutItem shortcutItem, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(-280731226, new Object[]{collectionShortcutsAdapter, shortcutItem, view}, 280731227, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
        int i4 = IsEnabledMessage + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
