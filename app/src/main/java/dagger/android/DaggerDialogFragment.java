package dagger.android;

import android.app.DialogFragment;
import android.content.Context;
import android.os.Bundle;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public abstract class DaggerDialogFragment extends DialogFragment implements HasAndroidInjector {

    @Inject
    DispatchingAndroidInjector<Object> androidInjector;

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onAttach(Context context) {
        AndroidInjection.ColorUtilsCompanion(this);
        super.onAttach(context);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
