package com.facetec.sdk;

import android.hardware.Camera;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class br {
    private static final float[] e = {1.7f, 1.6f, 1.5f, 1.4f, 1.3f};

    br() {
    }

    static ao b(Camera camera) {
        List<Camera.Size> supportedPreviewSizes = camera.getParameters().getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        for (Camera.Size size : supportedPreviewSizes) {
            arrayList.add(new ao(size.width, size.height));
        }
        return c(arrayList);
    }

    static ao e(Size[] sizeArr) {
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            arrayList.add(new ao(size.getWidth(), size.getHeight()));
        }
        return c(arrayList);
    }

    private static ao c(List<ao> list) {
        ArrayList arrayList = new ArrayList();
        Collections.sort(list, new Comparator() { // from class: com.facetec.sdk.br$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return br.a((ao) obj, (ao) obj2);
            }
        });
        double dRandom = Math.random();
        int i = 3;
        for (float f : e) {
            for (ao aoVar : list) {
                float f2 = aoVar.b;
                float f3 = aoVar.c;
                float f4 = f2 / f3;
                if (f4 >= f && f4 <= 1.9f) {
                    if (dRandom < 0.7d) {
                        if (f2 < 640.0f || f2 > 3840.0f) {
                            i = 1;
                        } else {
                            i = 1;
                            arrayList.add(aoVar);
                        }
                    } else if (dRandom < 0.85d) {
                        if (f2 >= 640.0f && f2 <= 1920.0f && f3 <= 1080.0f) {
                            arrayList.add(aoVar);
                        }
                    } else if (f2 <= 1920.0f && f3 <= 1080.0f && f2 >= 640.0f) {
                        arrayList.add(aoVar);
                    }
                }
            }
            if (arrayList.size() > 0) {
                break;
            }
        }
        cq.E(i);
        if (!arrayList.isEmpty()) {
            return (ao) arrayList.get(0);
        }
        return list.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(ao aoVar, ao aoVar2) {
        return (aoVar2.b * aoVar2.c) - (aoVar.b * aoVar.c);
    }
}
