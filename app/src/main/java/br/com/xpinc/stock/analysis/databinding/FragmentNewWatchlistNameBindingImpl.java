package br.com.xpinc.stock.analysis.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xpinc.stock.analysis.BR;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.generated.callback.AfterTextChanged;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentNewWatchlistNameBindingImpl extends FragmentNewWatchlistNameBinding implements AfterTextChanged.Listener {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray ToggleMessage;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanioncodec2 = 0;
    private static int _CREATION = 1;
    private final TextViewBindingAdapter.AfterTextChanged Messages_gKt;
    private final TextViewBindingAdapter.AfterTextChanged WakelockPlusApiCompanion;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.IconCompatParcelizer, 3);
        sparseIntArray.put(R.id.AudioAttributesCompatParcelizer, 4);
        sparseIntArray.put(R.id.INotificationSideChannelDefault, 5);
        int i = WakelockPlusApiCodec + 65;
        ArtificialStackFrames = i % 128;
        if (i % 2 == 0) {
            int i2 = 40 / 0;
        }
    }

    public FragmentNewWatchlistNameBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, WakelockPlusApi, ToggleMessage));
    }

    private FragmentNewWatchlistNameBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (TextInputLayout) objArr[5], (TextInputEditText) objArr[1], (TextInputEditText) objArr[2], (SomaTextView) objArr[3], (SomaTextView) objArr[4]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = constraintLayout;
        constraintLayout.setTag(null);
        this.FlutterError.setTag(null);
        this.IsEnabledMessage.setTag(null);
        setRootTag(view);
        this.Messages_gKt = new AfterTextChanged(this, 2);
        this.WakelockPlusApiCompanion = new AfterTextChanged(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = _CREATION + 13;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = BR.IsEnabledMessage;
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        if (BR.IsEnabledMessage == i) {
            ColorUtils((CreateWatchListViewModel) obj);
            z = true;
        } else {
            z = false;
        }
        int i5 = _CREATION + 91;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // br.com.xpinc.stock.analysis.databinding.FragmentNewWatchlistNameBinding
    public final void ColorUtils(CreateWatchListViewModel createWatchListViewModel) {
        this.IsEnabledMessageCompanion = createWatchListViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 1;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0L;
        }
        CreateWatchListViewModel createWatchListViewModel = this.IsEnabledMessageCompanion;
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.FlutterError, null, null, this.WakelockPlusApiCompanion, null);
            TextViewBindingAdapter.setTextWatcher(this.IsEnabledMessage, null, null, this.Messages_gKt, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    @Override // br.com.xpinc.stock.analysis.generated.callback.AfterTextChanged.Listener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(int r13, android.text.Editable r14) {
        /*
            r12 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 1
            if (r13 == r1) goto L1f
            int r1 = br.com.xpinc.stock.analysis.databinding.FragmentNewWatchlistNameBindingImpl._CREATION
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.databinding.FragmentNewWatchlistNameBindingImpl.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            if (r13 != r0) goto L83
            br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel r13 = r12.IsEnabledMessageCompanion
            if (r13 == 0) goto L83
            if (r14 == 0) goto L83
            java.lang.String r14 = r14.toString()
            r13.ColorUtilsCompanion(r14)
            return
        L1f:
            br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel r13 = r12.IsEnabledMessageCompanion
            if (r13 == 0) goto L83
            int r2 = br.com.xpinc.stock.analysis.databinding.FragmentNewWatchlistNameBindingImpl.WakelockPlusApiCompanioncodec2
            int r2 = r2 + 119
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.databinding.FragmentNewWatchlistNameBindingImpl._CREATION = r3
            int r2 = r2 % r0
            r4 = 0
            if (r2 != 0) goto L35
            r2 = 12
            int r2 = r2 / r4
            if (r14 == 0) goto L83
            goto L37
        L35:
            if (r14 == 0) goto L83
        L37:
            int r3 = r3 + 27
            int r2 = r3 % 128
            br.com.xpinc.stock.analysis.databinding.FragmentNewWatchlistNameBindingImpl.WakelockPlusApiCompanioncodec2 = r2
            int r3 = r3 % r0
            java.lang.String r14 = r14.toString()
            java.lang.Object[] r5 = new java.lang.Object[r0]
            if (r3 != 0) goto L64
            r5[r4] = r13
            r5[r1] = r14
            int r7 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r8 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r11 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r10 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            r6 = 1409259426(0x53ff97a2, float:2.1955213E12)
            r9 = -1409259422(0xffffffffac006862, float:-1.8247838E-12)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel.IsEnabledMessageCompanion(r5, r6, r7, r8, r9, r10, r11)
            goto L83
        L64:
            r5[r4] = r13
            r5[r1] = r14
            int r7 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r8 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r11 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r10 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            r6 = 1409259426(0x53ff97a2, float:2.1955213E12)
            r9 = -1409259422(0xffffffffac006862, float:-1.8247838E-12)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel.IsEnabledMessageCompanion(r5, r6, r7, r8, r9, r10, r11)
            r13 = 0
            throw r13
        L83:
            int r13 = br.com.xpinc.stock.analysis.databinding.FragmentNewWatchlistNameBindingImpl.WakelockPlusApiCompanioncodec2
            int r13 = r13 + 91
            int r14 = r13 % 128
            br.com.xpinc.stock.analysis.databinding.FragmentNewWatchlistNameBindingImpl._CREATION = r14
            int r13 = r13 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.databinding.FragmentNewWatchlistNameBindingImpl.ColorUtils(int, android.text.Editable):void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = _CREATION;
        int i5 = i4 + 95;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 43;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 84 / 0;
        }
        return false;
    }
}
