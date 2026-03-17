package androidx.work.impl;

import androidx.view.MutableLiveData;
import androidx.work.Operation;
import androidx.work.impl.utils.futures.SettableFuture;

/* JADX INFO: loaded from: classes2.dex */
public class OperationImpl implements Operation {
    private final MutableLiveData<Operation.State> IsEnabledMessage = new MutableLiveData<>();
    private final SettableFuture<Operation.State.SUCCESS> FlutterError = SettableFuture.ColorUtilsCompanion();

    public OperationImpl() {
        IsEnabledMessage(Operation.ColorUtilsCompanion);
    }

    public final void IsEnabledMessage(Operation.State state) {
        this.IsEnabledMessage.postValue(state);
        if (state instanceof Operation.State.SUCCESS) {
            this.FlutterError.ColorUtils((Operation.State.SUCCESS) state);
        } else if (state instanceof Operation.State.FAILURE) {
            this.FlutterError.IsEnabledMessage(((Operation.State.FAILURE) state).IsEnabledMessage);
        }
    }
}
