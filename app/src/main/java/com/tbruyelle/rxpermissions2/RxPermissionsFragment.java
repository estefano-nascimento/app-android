package com.tbruyelle.rxpermissions2;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class RxPermissionsFragment extends Fragment {
    Map<String, PublishSubject<Permission>> ColorUtilsCompanion = new HashMap();
    boolean IsEnabledMessage;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 42) {
            return;
        }
        boolean[] zArr = new boolean[strArr.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            zArr[i2] = shouldShowRequestPermissionRationale(strArr[i2]);
        }
        int length = strArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            String str = strArr[i3];
            if (this.IsEnabledMessage) {
                String str2 = RxPermissions.ColorUtilsCompanion;
            }
            PublishSubject<Permission> publishSubject = this.ColorUtilsCompanion.get(strArr[i3]);
            if (publishSubject == null) {
                String str3 = RxPermissions.ColorUtilsCompanion;
                return;
            }
            this.ColorUtilsCompanion.remove(strArr[i3]);
            publishSubject.onNext(new Permission(strArr[i3], iArr[i3] == 0, zArr[i3]));
            publishSubject.onComplete();
        }
    }
}
