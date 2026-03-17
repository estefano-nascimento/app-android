package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: loaded from: classes2.dex */
class FragmentLayoutInflaterFactory implements LayoutInflater.Factory2 {
    final FragmentManager IsEnabledMessageCompanion;

    FragmentLayoutInflaterFactory(FragmentManager fragmentManager) {
        this.IsEnabledMessageCompanion = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        final FragmentStateManager fragmentStateManagerColorUtilsCompanion;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.IsEnabledMessageCompanion);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, Constants.CLASS);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FlutterError);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(R.styleable.ToggleMessage);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.IsEnabledMessageCompanion, -1);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.WakelockPlusApi);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !FragmentFactory.ColorUtilsCompanion(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(attributeSet.getPositionDescription());
            sb.append(": Must specify unique android:id, android:tag, or have a parent with an id for ");
            sb.append(attributeValue);
            throw new IllegalArgumentException(sb.toString());
        }
        Fragment fragmentFindFragmentById = resourceId != -1 ? this.IsEnabledMessageCompanion.findFragmentById(resourceId) : null;
        if (fragmentFindFragmentById == null && string != null) {
            fragmentFindFragmentById = this.IsEnabledMessageCompanion.findFragmentByTag(string);
        }
        if (fragmentFindFragmentById == null && id != -1) {
            fragmentFindFragmentById = this.IsEnabledMessageCompanion.findFragmentById(id);
        }
        if (fragmentFindFragmentById == null) {
            fragmentFindFragmentById = this.IsEnabledMessageCompanion._BOUNDARY().FlutterError(context.getClassLoader(), attributeValue);
            fragmentFindFragmentById.mFromLayout = true;
            fragmentFindFragmentById.mFragmentId = resourceId != 0 ? resourceId : id;
            fragmentFindFragmentById.mContainerId = id;
            fragmentFindFragmentById.mTag = string;
            fragmentFindFragmentById.mInLayout = true;
            fragmentFindFragmentById.mFragmentManager = this.IsEnabledMessageCompanion;
            fragmentFindFragmentById.mHost = this.IsEnabledMessageCompanion.WakelockPlusApiCodec;
            fragmentFindFragmentById.onInflate(this.IsEnabledMessageCompanion.WakelockPlusApiCodec.getIsEnabledMessage(), attributeSet, fragmentFindFragmentById.mSavedFragmentState);
            fragmentStateManagerColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtils(fragmentFindFragmentById);
            FragmentManager.FlutterError(2);
        } else {
            if (fragmentFindFragmentById.mInLayout) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(attributeSet.getPositionDescription());
                sb2.append(": Duplicate id 0x");
                sb2.append(Integer.toHexString(resourceId));
                sb2.append(", tag ");
                sb2.append(string);
                sb2.append(", or parent id 0x");
                sb2.append(Integer.toHexString(id));
                sb2.append(" with another fragment for ");
                sb2.append(attributeValue);
                throw new IllegalArgumentException(sb2.toString());
            }
            fragmentFindFragmentById.mInLayout = true;
            fragmentFindFragmentById.mFragmentManager = this.IsEnabledMessageCompanion;
            fragmentFindFragmentById.mHost = this.IsEnabledMessageCompanion.WakelockPlusApiCodec;
            fragmentFindFragmentById.onInflate(this.IsEnabledMessageCompanion.WakelockPlusApiCodec.getIsEnabledMessage(), attributeSet, fragmentFindFragmentById.mSavedFragmentState);
            fragmentStateManagerColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(fragmentFindFragmentById);
            FragmentManager.FlutterError(2);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        FragmentStrictMode.IsEnabledMessage(fragmentFindFragmentById, viewGroup);
        fragmentFindFragmentById.mContainer = viewGroup;
        fragmentStateManagerColorUtilsCompanion.ColorUtils();
        fragmentStateManagerColorUtilsCompanion.IsEnabledMessage();
        if (fragmentFindFragmentById.mView == null) {
            StringBuilder sb3 = new StringBuilder("Fragment ");
            sb3.append(attributeValue);
            sb3.append(" did not create a view.");
            throw new IllegalStateException(sb3.toString());
        }
        if (resourceId != 0) {
            fragmentFindFragmentById.mView.setId(resourceId);
        }
        if (fragmentFindFragmentById.mView.getTag() == null) {
            fragmentFindFragmentById.mView.setTag(string);
        }
        fragmentFindFragmentById.mView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.fragment.app.FragmentLayoutInflaterFactory.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
                Fragment fragment = fragmentStateManagerColorUtilsCompanion.ColorUtils;
                fragmentStateManagerColorUtilsCompanion.ColorUtils();
                SpecialEffectsController.IsEnabledMessage((ViewGroup) fragment.mView.getParent(), FragmentLayoutInflaterFactory.this.IsEnabledMessageCompanion).FlutterError();
            }
        });
        return fragmentFindFragmentById.mView;
    }
}
