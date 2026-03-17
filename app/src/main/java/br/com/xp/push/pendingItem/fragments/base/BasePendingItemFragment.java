package br.com.xp.push.pendingItem.fragments.base;

import android.content.Context;
import br.com.xp.base.BaseFragment;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.push.pendingItem.presentation.view.PendingItemListener;
import br.com.xp.push.summary.domain.model.PendingItem;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/base/BasePendingItemFragment;", "Lbr/com/xp/base/BaseFragment;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "p1", "ColorUtilsCompanion", "(Lbr/com/xp/push/summary/domain/model/PendingItem;Ljava/util/ArrayList;)V", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "Lbr/com/xp/push/pendingItem/presentation/view/PendingItemListener;", "IsEnabledMessageCompanion", "Lbr/com/xp/push/pendingItem/presentation/view/PendingItemListener;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BasePendingItemFragment extends BaseFragment {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private PendingItemListener ColorUtils;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // br.com.xp.base.BaseFragment, dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public void onAttach(Context p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                super.onAttach(p0);
                this.ColorUtils = (PendingItemListener) p0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                super.onAttach(p0);
                this.ColorUtils = (PendingItemListener) p0;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" must implement PendingItemListener");
            throw new ClassCastException(sb.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        r2 = r2 + 95;
        br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment.ColorUtilsCompanion = r2 % 128;
        r2 = r2 % 2;
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        r3.ColorUtilsCompanion(r4, r5);
        r3 = br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment.ColorUtilsCompanion + 107;
        br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment.ColorUtils = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if ((r3 % 2) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        r3 = 4 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onItemAccepted");
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r7 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r7 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if ((r6 & 2) == 0) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void ColorUtilsCompanion$default(br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment r3, br.com.xp.push.summary.domain.model.PendingItem r4, java.util.ArrayList r5, int r6, java.lang.Object r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment.ColorUtilsCompanion
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L15
            r1 = 43
            int r1 = r1 / 0
            if (r7 != 0) goto L34
            goto L17
        L15:
            if (r7 != 0) goto L34
        L17:
            r6 = r6 & r0
            if (r6 == 0) goto L22
            int r2 = r2 + 95
            int r5 = r2 % 128
            br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment.ColorUtilsCompanion = r5
            int r2 = r2 % r0
            r5 = 0
        L22:
            r3.ColorUtilsCompanion(r4, r5)
            int r3 = br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment.ColorUtilsCompanion
            int r3 = r3 + 107
            int r4 = r3 % 128
            br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment.ColorUtils = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L33
            r3 = 4
            int r3 = r3 / 0
        L33:
            return
        L34:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = "Super calls with default arguments not supported in this target, function: onItemAccepted"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment.ColorUtilsCompanion$default(br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment, br.com.xp.push.summary.domain.model.PendingItem, java.util.ArrayList, int, java.lang.Object):void");
    }

    public final void ColorUtilsCompanion(PendingItem p0, ArrayList<Key> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PendingItemListener pendingItemListener = this.ColorUtils;
        if (pendingItemListener != null) {
            int i2 = ColorUtilsCompanion + 121;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            pendingItemListener.ColorUtils(p0, p1);
        }
        int i4 = ColorUtilsCompanion + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(PendingItem p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PendingItemListener pendingItemListener = this.ColorUtils;
        if (pendingItemListener != null) {
            int i2 = ColorUtils + 65;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            pendingItemListener.ToggleMessage(p0);
            if (i3 == 0) {
                throw null;
            }
            int i4 = ColorUtils + 29;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = ColorUtilsCompanion + 15;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }
}
