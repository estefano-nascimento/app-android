package androidx.camera.view;

import androidx.view.LiveData;
import androidx.view.MediatorLiveData;
import androidx.view.Observer;

/* JADX INFO: loaded from: classes2.dex */
final class ForwardingLiveData<T> extends MediatorLiveData<T> {
    private LiveData<T> ColorUtilsCompanion;

    ForwardingLiveData() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void IsEnabledMessageCompanion(LiveData<T> liveData) {
        LiveData<T> liveData2 = this.ColorUtilsCompanion;
        if (liveData2 != null) {
            super.removeSource(liveData2);
        }
        this.ColorUtilsCompanion = liveData;
        super.addSource(liveData, new Observer() { // from class: androidx.camera.view.ForwardingLiveData$$ExternalSyntheticLambda0
            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                this.ColorUtils.setValue(obj);
            }
        });
    }

    @Override // androidx.view.LiveData
    public final T getValue() {
        LiveData<T> liveData = this.ColorUtilsCompanion;
        if (liveData == null) {
            return null;
        }
        return liveData.getValue();
    }
}
