package androidx.fragment.app;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.CancellationSignal;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentTransitionImpl {
    public abstract Object ColorUtils(Object obj, Object obj2, Object obj3);

    public abstract void ColorUtils(ViewGroup viewGroup, Object obj);

    public abstract void ColorUtils(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    public void ColorUtils(Object obj, Runnable runnable) {
    }

    public boolean ColorUtils(Object obj) {
        return false;
    }

    public void ColorUtilsCompanion(Object obj) {
    }

    public void ColorUtilsCompanion(Object obj, float f) {
    }

    public abstract void ColorUtilsCompanion(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    public abstract Object FlutterError(Object obj);

    public abstract Object FlutterError(Object obj, Object obj2, Object obj3);

    public abstract void FlutterError(Object obj, Rect rect);

    public abstract void FlutterError(Object obj, View view);

    public abstract Object IsEnabledMessage(Object obj);

    public abstract void IsEnabledMessage(Object obj, View view);

    public abstract void IsEnabledMessage(Object obj, View view, ArrayList<View> arrayList);

    public Object IsEnabledMessageCompanion(ViewGroup viewGroup, Object obj) {
        return null;
    }

    public abstract void IsEnabledMessageCompanion(Object obj, View view, ArrayList<View> arrayList);

    public abstract void IsEnabledMessageCompanion(Object obj, ArrayList<View> arrayList);

    public abstract boolean IsEnabledMessageCompanion(Object obj);

    protected void ColorUtilsCompanion(View view, Rect rect) {
        if (view.isAttachedToWindow()) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            view.getRootView().getLocationOnScreen(new int[2]);
            rectF.offset(r1[0], r1[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    public boolean FlutterError() {
        FragmentManager.FlutterError(4);
        return false;
    }

    ArrayList<String> FlutterError(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = arrayList.get(i);
            arrayList2.add(ViewCompat.ICustomTabsCallback_Parcel(view));
            ViewCompat.FlutterError(view, (String) null);
        }
        return arrayList2;
    }

    void IsEnabledMessage(View view, final ArrayList<View> arrayList, final ArrayList<View> arrayList2, final ArrayList<String> arrayList3, Map<String, String> map) {
        final int size = arrayList2.size();
        final ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            String strICustomTabsCallback_Parcel = ViewCompat.ICustomTabsCallback_Parcel(view2);
            arrayList4.add(strICustomTabsCallback_Parcel);
            if (strICustomTabsCallback_Parcel != null) {
                ViewCompat.FlutterError(view2, (String) null);
                String str = map.get(strICustomTabsCallback_Parcel);
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    if (str.equals(arrayList3.get(i2))) {
                        ViewCompat.FlutterError(arrayList2.get(i2), strICustomTabsCallback_Parcel);
                        break;
                    }
                    i2++;
                }
            }
        }
        OneShotPreDrawListener.ColorUtils(view, new Runnable() { // from class: androidx.fragment.app.FragmentTransitionImpl.1
            @Override // java.lang.Runnable
            public void run() {
                for (int i3 = 0; i3 < size; i3++) {
                    ViewCompat.FlutterError((View) arrayList2.get(i3), (String) arrayList3.get(i3));
                    ViewCompat.FlutterError((View) arrayList.get(i3), (String) arrayList4.get(i3));
                }
            }
        });
    }

    public void FlutterError(Fragment fragment, Object obj, CancellationSignal cancellationSignal, Runnable runnable) {
        ColorUtils(fragment, obj, cancellationSignal, null, runnable);
    }

    public void ColorUtils(Fragment fragment, Object obj, CancellationSignal cancellationSignal, Runnable runnable, Runnable runnable2) {
        runnable2.run();
    }

    protected static void IsEnabledMessageCompanion(List<View> list, View view) {
        int size = list.size();
        if (ColorUtils(list, view, size)) {
            return;
        }
        if (ViewCompat.ICustomTabsCallback_Parcel(view) != null) {
            list.add(view);
        }
        for (int i = size; i < list.size(); i++) {
            View view2 = list.get(i);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (!ColorUtils(list, childAt, size) && ViewCompat.ICustomTabsCallback_Parcel(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    private static boolean ColorUtils(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    public static boolean IsEnabledMessage(List list) {
        return list == null || list.isEmpty();
    }
}
