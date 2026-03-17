package androidx.preference;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.preference.PreferenceManager;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class Preference implements Comparable<Preference> {
    private boolean ArtificialStackFrames;
    private boolean ColorUtils;
    private final Context ColorUtilsCompanion;
    private boolean CoroutineDebuggingKt;
    private final View.OnClickListener FlutterError;
    private int ICustomTabsCallback;
    private Intent ICustomTabsCallbackDefault;
    private OnPreferenceClickListener ICustomTabsCallbackStub;
    private OnPreferenceCopyListener ICustomTabsCallbackStubProxy;
    private OnPreferenceChangeInternalListener ICustomTabsCallback_Parcel;
    private int ICustomTabsService;
    private OnPreferenceChangeListener ICustomTabsServiceDefault;
    private PreferenceDataStore ICustomTabsServiceStub;
    private boolean ICustomTabsServiceStubProxy;
    private int ICustomTabsService_Parcel;
    private PreferenceGroup IEngagementSignalsCallback;
    private boolean IEngagementSignalsCallbackDefault;
    private CharSequence IEngagementSignalsCallbackStub;
    private boolean IEngagementSignalsCallbackStubProxy;
    private PreferenceManager IEngagementSignalsCallback_Parcel;
    private boolean IPostMessageService;
    private boolean IPostMessageServiceDefault;
    private boolean IPostMessageServiceStub;
    private int IPostMessageServiceStubProxy;
    private CharSequence IPostMessageService_Parcel;
    private boolean ITrustedWebActivityCallback;
    private SummaryProvider ITrustedWebActivityCallbackDefault;
    private int ITrustedWebActivityCallbackStub;
    private boolean IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private Object Messages_gKt;
    private List<Preference> ToggleMessage;
    private boolean ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private Drawable WakelockPlusApiCodec;
    private String WakelockPlusApiCompanion;
    private Bundle WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private String WakelockPlusApiCompanioncodec2;
    private long _BOUNDARY;
    private String _CREATION;

    interface OnPreferenceChangeInternalListener {
        void FlutterError();

        void IsEnabledMessageCompanion(Preference preference);
    }

    public interface OnPreferenceChangeListener {
        boolean ColorUtils();
    }

    public interface OnPreferenceClickListener {
        boolean IsEnabledMessageCompanion();
    }

    public interface SummaryProvider<T extends Preference> {
        CharSequence ColorUtils(T t);
    }

    protected void ColorUtils() {
    }

    protected Object IsEnabledMessageCompanion(TypedArray typedArray, int i) {
        return null;
    }

    @Deprecated
    public void IsEnabledMessageCompanion(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
    }

    public Preference(Context context, AttributeSet attributeSet, int i, int i2) {
        this.ICustomTabsService_Parcel = Integer.MAX_VALUE;
        this.IPostMessageServiceStubProxy = 0;
        this.ArtificialStackFrames = true;
        this.IPostMessageServiceDefault = true;
        this.IEngagementSignalsCallbackDefault = true;
        this.WakelockPlusApi = true;
        this.ICustomTabsServiceStubProxy = true;
        this.IPostMessageServiceStub = true;
        this.IsEnabledMessageCompanion = true;
        this.IsEnabledMessage = true;
        this.IEngagementSignalsCallbackStubProxy = true;
        this.IPostMessageService = true;
        this.ICustomTabsService = R.layout.ColorUtils;
        this.FlutterError = new View.OnClickListener() { // from class: androidx.preference.Preference.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Callback.onClick_enter(view);
                try {
                    Preference.this.IsEnabledMessage(view);
                } finally {
                    Callback.onClick_exit();
                }
            }
        };
        this.ColorUtilsCompanion = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ITrustedWebActivityCallbackDefault, i, i2);
        this.ICustomTabsCallback = TypedArrayUtils.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImplApi215, R.styleable.AudioAttributesCompatParcelizer, 0);
        this._CREATION = TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImplApi213, R.styleable.MediaBrowserCompatApi21Impl);
        this.IPostMessageService_Parcel = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImplBase6, R.styleable.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
        this.IEngagementSignalsCallbackStub = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImplBase5, R.styleable.MediaBrowserCompatCustomActionCallback);
        this.ICustomTabsService_Parcel = TypedArrayUtils.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImplApi23, R.styleable.AudioAttributesImplBaseParcelizer);
        this.WakelockPlusApiCompanioncodec2 = TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImplApi214, R.styleable.AudioAttributesImplApi26Parcelizer);
        this.ICustomTabsService = TypedArrayUtils.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImplBase, R.styleable.MediaBrowserCompatCallbackHandler, R.layout.ColorUtils);
        this.ITrustedWebActivityCallbackStub = TypedArrayUtils.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImplBase4, R.styleable.MediaBrowserCompatMediaBrowserImplApi21, 0);
        this.ArtificialStackFrames = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatItemReceiver, R.styleable.AudioAttributesImplApi21Parcelizer, true);
        this.IPostMessageServiceDefault = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImplApi26, R.styleable.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, true);
        this.IEngagementSignalsCallbackDefault = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImplBase1, R.styleable.MediaBrowserCompat, true);
        this.WakelockPlusApiCompanion = TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImpl, R.styleable.write);
        int i3 = R.styleable.INotificationSideChannel_Parcel;
        this.IsEnabledMessageCompanion = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, i3, i3, this.IPostMessageServiceDefault);
        int i4 = R.styleable.INotificationSideChannelStub;
        this.IsEnabledMessage = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, i4, i4, this.IPostMessageServiceDefault);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.MediaBrowserCompatItemCallbackItemCallbackApi23)) {
            this.Messages_gKt = IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatItemCallbackItemCallbackApi23);
        } else if (typedArrayObtainStyledAttributes.hasValue(R.styleable.IconCompatParcelizer)) {
            this.Messages_gKt = IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.IconCompatParcelizer);
        }
        this.IPostMessageService = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImplApi217, R.styleable.MediaBrowserCompatItemCallback, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R.styleable.MediaBrowserCompatMediaBrowserImplBase3);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = zHasValue;
        if (zHasValue) {
            this.IEngagementSignalsCallbackStubProxy = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImplBase3, R.styleable.MediaBrowserCompatCustomActionResultReceiver, true);
        }
        this.CoroutineDebuggingKt = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatMediaBrowserImplApi216, R.styleable.MediaBrowserCompatConnectionCallback, false);
        int i5 = R.styleable.MediaBrowserCompatMediaBrowserImplApi212;
        this.IPostMessageServiceStub = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, i5, i5, true);
        int i6 = R.styleable.MediaBrowserCompatMediaBrowserImplApi211;
        this.ToggleMessageCompanion = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, i6, i6, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public Preference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, TypedArrayUtils.IsEnabledMessageCompanion(context, R.attr.ToggleMessageCompanion, android.R.attr.preferenceStyle));
    }

    public Preference(Context context) {
        this(context, null);
    }

    public Bundle ToggleMessageCompanion() {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Bundle();
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public void ColorUtilsCompanion(PreferenceViewHolder preferenceViewHolder) {
        Integer numValueOf;
        View view = preferenceViewHolder.itemView;
        view.setOnClickListener(this.FlutterError);
        view.setId(this.IPostMessageServiceStubProxy);
        TextView textView = (TextView) preferenceViewHolder.FlutterError(android.R.id.summary);
        if (textView != null) {
            CharSequence charSequenceWakelockPlusApiCompanion = WakelockPlusApiCompanion();
            if (!TextUtils.isEmpty(charSequenceWakelockPlusApiCompanion)) {
                textView.setText(charSequenceWakelockPlusApiCompanion);
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            } else {
                textView.setVisibility(8);
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        TextView textView2 = (TextView) preferenceViewHolder.FlutterError(android.R.id.title);
        if (textView2 != null) {
            CharSequence charSequenceICustomTabsServiceDefault = ICustomTabsServiceDefault();
            if (!TextUtils.isEmpty(charSequenceICustomTabsServiceDefault)) {
                textView2.setText(charSequenceICustomTabsServiceDefault);
                textView2.setVisibility(0);
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    textView2.setSingleLine(this.IEngagementSignalsCallbackStubProxy);
                }
                if (!ICustomTabsServiceStubProxy() && ICustomTabsCallbackStubProxy() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            } else {
                textView2.setVisibility(8);
            }
        }
        ImageView imageView = (ImageView) preferenceViewHolder.FlutterError(android.R.id.icon);
        if (imageView != null) {
            int i = this.ICustomTabsCallback;
            if (i != 0 || this.WakelockPlusApiCodec != null) {
                if (this.WakelockPlusApiCodec == null) {
                    this.WakelockPlusApiCodec = AppCompatResources.ColorUtilsCompanion(this.ColorUtilsCompanion, i);
                }
                Drawable drawable = this.WakelockPlusApiCodec;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.WakelockPlusApiCodec != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(this.CoroutineDebuggingKt ? 4 : 8);
            }
        }
        View viewFlutterError = preferenceViewHolder.FlutterError(R.id.ColorUtils);
        if (viewFlutterError == null) {
            viewFlutterError = preferenceViewHolder.FlutterError(android.R.id.icon_frame);
        }
        if (viewFlutterError != null) {
            if (this.WakelockPlusApiCodec != null) {
                viewFlutterError.setVisibility(0);
            } else {
                viewFlutterError.setVisibility(this.CoroutineDebuggingKt ? 4 : 8);
            }
        }
        if (this.IPostMessageService) {
            FlutterError(view, ICustomTabsCallbackStubProxy());
        } else {
            FlutterError(view, true);
        }
        boolean zICustomTabsServiceStubProxy = ICustomTabsServiceStubProxy();
        view.setFocusable(zICustomTabsServiceStubProxy);
        view.setClickable(zICustomTabsServiceStubProxy);
        preferenceViewHolder.FlutterError = this.IsEnabledMessageCompanion;
        preferenceViewHolder.IsEnabledMessageCompanion = this.IsEnabledMessage;
        boolean zICustomTabsCallbackStub = ICustomTabsCallbackStub();
        if (zICustomTabsCallbackStub && this.ICustomTabsCallbackStubProxy == null) {
            this.ICustomTabsCallbackStubProxy = new OnPreferenceCopyListener(this);
        }
        view.setOnCreateContextMenuListener(zICustomTabsCallbackStub ? this.ICustomTabsCallbackStubProxy : null);
        view.setLongClickable(zICustomTabsCallbackStub);
        if (!zICustomTabsCallbackStub || zICustomTabsServiceStubProxy) {
            return;
        }
        ViewCompat.ColorUtilsCompanion(view, (Drawable) null);
    }

    private void FlutterError(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                FlutterError(viewGroup.getChildAt(childCount), z);
            }
        }
    }

    public void ColorUtils(int i) {
        if (i != this.ICustomTabsService_Parcel) {
            this.ICustomTabsService_Parcel = i;
            IEngagementSignalsCallback();
        }
    }

    public void ColorUtilsCompanion(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.IPostMessageService_Parcel)) {
            return;
        }
        this.IPostMessageService_Parcel = charSequence;
        IsEnabledMessageCompanion();
    }

    public void WakelockPlusApiCompanion(int i) {
        ColorUtilsCompanion(this.ColorUtilsCompanion.getString(i));
    }

    public void IsEnabledMessageCompanion(Drawable drawable) {
        if (this.WakelockPlusApiCodec != drawable) {
            this.WakelockPlusApiCodec = drawable;
            this.ICustomTabsCallback = 0;
            IsEnabledMessageCompanion();
        }
    }

    public void FlutterError(int i) {
        IsEnabledMessageCompanion(AppCompatResources.ColorUtilsCompanion(this.ColorUtilsCompanion, i));
        this.ICustomTabsCallback = i;
    }

    public Drawable ArtificialStackFrames() {
        int i;
        if (this.WakelockPlusApiCodec == null && (i = this.ICustomTabsCallback) != 0) {
            this.WakelockPlusApiCodec = AppCompatResources.ColorUtilsCompanion(this.ColorUtilsCompanion, i);
        }
        return this.WakelockPlusApiCodec;
    }

    public CharSequence WakelockPlusApiCompanion() {
        return _BOUNDARY() != null ? _BOUNDARY().ColorUtils(this) : this.IEngagementSignalsCallbackStub;
    }

    public void IsEnabledMessage(CharSequence charSequence) {
        if (_BOUNDARY() != null) {
            throw new IllegalStateException("Preference already has a SummaryProvider set.");
        }
        if (TextUtils.equals(this.IEngagementSignalsCallbackStub, charSequence)) {
            return;
        }
        this.IEngagementSignalsCallbackStub = charSequence;
        IsEnabledMessageCompanion();
    }

    public boolean ICustomTabsService() {
        return !TextUtils.isEmpty(this._CREATION);
    }

    protected boolean IPostMessageServiceDefault() {
        return this.IEngagementSignalsCallback_Parcel != null && IEngagementSignalsCallbackDefault() && ICustomTabsService();
    }

    public final void IsEnabledMessage(SummaryProvider summaryProvider) {
        this.ITrustedWebActivityCallbackDefault = summaryProvider;
        IsEnabledMessageCompanion();
    }

    public boolean IsEnabledMessageCompanion(Object obj) {
        OnPreferenceChangeListener onPreferenceChangeListener = this.ICustomTabsServiceDefault;
        return onPreferenceChangeListener == null || onPreferenceChangeListener.ColorUtils();
    }

    protected void IsEnabledMessage(View view) {
        IPostMessageService();
    }

    public void IPostMessageService() {
        PreferenceManager.OnPreferenceTreeClickListener onPreferenceTreeClickListener;
        if (ICustomTabsCallbackStubProxy() && ICustomTabsServiceStubProxy()) {
            ColorUtils();
            OnPreferenceClickListener onPreferenceClickListener = this.ICustomTabsCallbackStub;
            if (onPreferenceClickListener != null) {
                onPreferenceClickListener.IsEnabledMessageCompanion();
                return;
            }
            PreferenceManager preferenceManagerICustomTabsCallback = ICustomTabsCallback();
            if ((preferenceManagerICustomTabsCallback == null || (onPreferenceTreeClickListener = preferenceManagerICustomTabsCallback.FlutterError) == null || !onPreferenceTreeClickListener.IsEnabledMessage()) && this.ICustomTabsCallbackDefault != null) {
                WakelockPlusApi().startActivity(this.ICustomTabsCallbackDefault);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public int compareTo(Preference preference) {
        int i = this.ICustomTabsService_Parcel;
        int i2 = preference.ICustomTabsService_Parcel;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.IPostMessageService_Parcel;
        CharSequence charSequence2 = preference.IPostMessageService_Parcel;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.IPostMessageService_Parcel.toString());
    }

    protected void IsEnabledMessageCompanion() {
        OnPreferenceChangeInternalListener onPreferenceChangeInternalListener = this.ICustomTabsCallback_Parcel;
        if (onPreferenceChangeInternalListener != null) {
            onPreferenceChangeInternalListener.IsEnabledMessageCompanion(this);
        }
    }

    protected void IEngagementSignalsCallback() {
        OnPreferenceChangeInternalListener onPreferenceChangeInternalListener = this.ICustomTabsCallback_Parcel;
        if (onPreferenceChangeInternalListener != null) {
            onPreferenceChangeInternalListener.FlutterError();
        }
    }

    public void ICustomTabsServiceStub() {
        Messages_gKt();
    }

    public void IEngagementSignalsCallback_Parcel() {
        IEngagementSignalsCallbackStub();
        this.ITrustedWebActivityCallback = true;
    }

    private void Messages_gKt() {
        if (TextUtils.isEmpty(this.WakelockPlusApiCompanion)) {
            return;
        }
        Preference preferenceFlutterError = FlutterError(this.WakelockPlusApiCompanion);
        if (preferenceFlutterError != null) {
            preferenceFlutterError.FlutterError(this);
            return;
        }
        StringBuilder sb = new StringBuilder("Dependency \"");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append("\" not found for preference \"");
        sb.append(this._CREATION);
        sb.append("\" (title: \"");
        sb.append((Object) this.IPostMessageService_Parcel);
        sb.append("\"");
        throw new IllegalStateException(sb.toString());
    }

    private void IEngagementSignalsCallbackStub() {
        Preference preferenceFlutterError;
        String str = this.WakelockPlusApiCompanion;
        if (str == null || (preferenceFlutterError = FlutterError(str)) == null) {
            return;
        }
        preferenceFlutterError.IsEnabledMessageCompanion(this);
    }

    protected <T extends Preference> T FlutterError(String str) {
        PreferenceScreen preferenceScreen;
        PreferenceManager preferenceManager = this.IEngagementSignalsCallback_Parcel;
        if (preferenceManager == null || (preferenceScreen = preferenceManager.WakelockPlusApiCompanion) == null) {
            return null;
        }
        return (T) preferenceScreen.ColorUtils((CharSequence) str);
    }

    private void FlutterError(Preference preference) {
        if (this.ToggleMessage == null) {
            this.ToggleMessage = new ArrayList();
        }
        this.ToggleMessage.add(preference);
        preference.IsEnabledMessageCompanion(this, FlutterError());
    }

    private void IsEnabledMessageCompanion(Preference preference) {
        List<Preference> list = this.ToggleMessage;
        if (list != null) {
            list.remove(preference);
        }
    }

    public void IsEnabledMessageCompanion(boolean z) {
        List<Preference> list = this.ToggleMessage;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i).IsEnabledMessageCompanion(this, z);
        }
    }

    public void IsEnabledMessageCompanion(Preference preference, boolean z) {
        if (this.WakelockPlusApi == z) {
            this.WakelockPlusApi = !z;
            IsEnabledMessageCompanion(FlutterError());
            IsEnabledMessageCompanion();
        }
    }

    public void IsEnabledMessage(Preference preference, boolean z) {
        if (this.ICustomTabsServiceStubProxy == z) {
            this.ICustomTabsServiceStubProxy = !z;
            IsEnabledMessageCompanion(FlutterError());
            IsEnabledMessageCompanion();
        }
    }

    public boolean FlutterError() {
        return !ICustomTabsCallbackStubProxy();
    }

    protected boolean IsEnabledMessageCompanion(String str) {
        if (!IPostMessageServiceDefault()) {
            return false;
        }
        if (TextUtils.equals(str, ColorUtils((String) null))) {
            return true;
        }
        if (CoroutineDebuggingKt() != null) {
            PreferenceDataStore.ColorUtils();
        } else {
            SharedPreferences.Editor editorIsEnabledMessage = this.IEngagementSignalsCallback_Parcel.IsEnabledMessage();
            editorIsEnabledMessage.putString(this._CREATION, str);
            IsEnabledMessage(editorIsEnabledMessage);
        }
        return true;
    }

    protected String ColorUtils(String str) {
        if (!IPostMessageServiceDefault()) {
            return str;
        }
        if (CoroutineDebuggingKt() != null) {
            return PreferenceDataStore.FlutterError(str);
        }
        return this.IEngagementSignalsCallback_Parcel.ColorUtils().getString(this._CREATION, str);
    }

    public boolean IsEnabledMessageCompanion(Set<String> set) {
        if (!IPostMessageServiceDefault()) {
            return false;
        }
        if (set.equals(IsEnabledMessage((Set<String>) null))) {
            return true;
        }
        if (CoroutineDebuggingKt() != null) {
            PreferenceDataStore.ColorUtilsCompanion();
        } else {
            SharedPreferences.Editor editorIsEnabledMessage = this.IEngagementSignalsCallback_Parcel.IsEnabledMessage();
            editorIsEnabledMessage.putStringSet(this._CREATION, set);
            IsEnabledMessage(editorIsEnabledMessage);
        }
        return true;
    }

    public Set<String> IsEnabledMessage(Set<String> set) {
        if (!IPostMessageServiceDefault()) {
            return set;
        }
        if (CoroutineDebuggingKt() != null) {
            return PreferenceDataStore.ColorUtilsCompanion(set);
        }
        return this.IEngagementSignalsCallback_Parcel.ColorUtils().getStringSet(this._CREATION, set);
    }

    protected boolean ColorUtilsCompanion(int i) {
        if (!IPostMessageServiceDefault()) {
            return false;
        }
        if (i == IsEnabledMessageCompanion(~i)) {
            return true;
        }
        if (CoroutineDebuggingKt() != null) {
            PreferenceDataStore.FlutterError();
        } else {
            SharedPreferences.Editor editorIsEnabledMessage = this.IEngagementSignalsCallback_Parcel.IsEnabledMessage();
            editorIsEnabledMessage.putInt(this._CREATION, i);
            IsEnabledMessage(editorIsEnabledMessage);
        }
        return true;
    }

    protected int IsEnabledMessageCompanion(int i) {
        if (!IPostMessageServiceDefault()) {
            return i;
        }
        if (CoroutineDebuggingKt() != null) {
            return PreferenceDataStore.IsEnabledMessageCompanion(i);
        }
        return this.IEngagementSignalsCallback_Parcel.ColorUtils().getInt(this._CREATION, i);
    }

    protected boolean FlutterError(boolean z) {
        if (!IPostMessageServiceDefault()) {
            return false;
        }
        if (z == ColorUtils(!z)) {
            return true;
        }
        if (CoroutineDebuggingKt() != null) {
            PreferenceDataStore.IsEnabledMessage();
        } else {
            SharedPreferences.Editor editorIsEnabledMessage = this.IEngagementSignalsCallback_Parcel.IsEnabledMessage();
            editorIsEnabledMessage.putBoolean(this._CREATION, z);
            IsEnabledMessage(editorIsEnabledMessage);
        }
        return true;
    }

    protected boolean ColorUtils(boolean z) {
        if (!IPostMessageServiceDefault()) {
            return z;
        }
        if (CoroutineDebuggingKt() != null) {
            return PreferenceDataStore.ColorUtilsCompanion(z);
        }
        return this.IEngagementSignalsCallback_Parcel.ColorUtils().getBoolean(this._CREATION, z);
    }

    public String toString() {
        return WakelockPlusApiCodec().toString();
    }

    StringBuilder WakelockPlusApiCodec() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequenceICustomTabsServiceDefault = ICustomTabsServiceDefault();
        if (!TextUtils.isEmpty(charSequenceICustomTabsServiceDefault)) {
            sb.append(charSequenceICustomTabsServiceDefault);
            sb.append(' ');
        }
        CharSequence charSequenceWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        if (!TextUtils.isEmpty(charSequenceWakelockPlusApiCompanion)) {
            sb.append(charSequenceWakelockPlusApiCompanion);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb;
    }

    public void ColorUtils(Bundle bundle) {
        ColorUtilsCompanion(bundle);
    }

    void ColorUtilsCompanion(Bundle bundle) {
        if (ICustomTabsService()) {
            this.ColorUtils = false;
            Parcelable parcelableIsEnabledMessage = IsEnabledMessage();
            if (!this.ColorUtils) {
                throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
            }
            if (parcelableIsEnabledMessage != null) {
                bundle.putParcelable(this._CREATION, parcelableIsEnabledMessage);
            }
        }
    }

    protected Parcelable IsEnabledMessage() {
        this.ColorUtils = true;
        return BaseSavedState.EMPTY_STATE;
    }

    public void IsEnabledMessage(Bundle bundle) {
        IsEnabledMessageCompanion(bundle);
    }

    void IsEnabledMessageCompanion(Bundle bundle) {
        Parcelable parcelable;
        if (!ICustomTabsService() || (parcelable = bundle.getParcelable(this._CREATION)) == null) {
            return;
        }
        this.ColorUtils = false;
        IsEnabledMessage(parcelable);
        if (!this.ColorUtils) {
            throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
        }
    }

    protected void IsEnabledMessage(Parcelable parcelable) {
        this.ColorUtils = true;
        if (parcelable != BaseSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    public static class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new Parcelable.Creator<BaseSavedState>() { // from class: androidx.preference.Preference.BaseSavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ BaseSavedState createFromParcel(Parcel parcel) {
                return new BaseSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ BaseSavedState[] newArray(int i) {
                return new BaseSavedState[i];
            }
        };

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }

        public BaseSavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    static class OnPreferenceCopyListener implements View.OnCreateContextMenuListener, MenuItem.OnMenuItemClickListener {
        private final Preference ColorUtilsCompanion;

        OnPreferenceCopyListener(Preference preference) {
            this.ColorUtilsCompanion = preference;
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            CharSequence charSequenceWakelockPlusApiCompanion = this.ColorUtilsCompanion.WakelockPlusApiCompanion();
            if (!this.ColorUtilsCompanion.ICustomTabsCallbackStub() || TextUtils.isEmpty(charSequenceWakelockPlusApiCompanion)) {
                return;
            }
            contextMenu.setHeaderTitle(charSequenceWakelockPlusApiCompanion);
            contextMenu.add(0, 0, 0, R.string.ColorUtilsCompanion).setOnMenuItemClickListener(this);
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            Callback.onMenuItemClick_enter(menuItem);
            try {
                ClipboardManager clipboardManager = (ClipboardManager) this.ColorUtilsCompanion.WakelockPlusApi().getSystemService("clipboard");
                CharSequence charSequenceWakelockPlusApiCompanion = this.ColorUtilsCompanion.WakelockPlusApiCompanion();
                clipboardManager.setPrimaryClip(ClipData.newPlainText("Preference", charSequenceWakelockPlusApiCompanion));
                Toast.makeText(this.ColorUtilsCompanion.WakelockPlusApi(), this.ColorUtilsCompanion.WakelockPlusApi().getString(R.string.IsEnabledMessage, charSequenceWakelockPlusApiCompanion), 0).show();
                return true;
            } finally {
                Callback.onMenuItemClick_exit();
            }
        }
    }

    private void IsEnabledMessage(SharedPreferences.Editor editor) {
        if (!this.IEngagementSignalsCallback_Parcel.IsEnabledMessage) {
            editor.apply();
        }
    }

    public PreferenceDataStore CoroutineDebuggingKt() {
        PreferenceDataStore preferenceDataStore = this.ICustomTabsServiceStub;
        if (preferenceDataStore != null) {
            return preferenceDataStore;
        }
        PreferenceManager preferenceManager = this.IEngagementSignalsCallback_Parcel;
        if (preferenceManager != null) {
            return preferenceManager.Messages_gKt;
        }
        return null;
    }

    final boolean IEngagementSignalsCallbackStubProxy() {
        return this.ITrustedWebActivityCallback;
    }

    public void FlutterError(OnPreferenceClickListener onPreferenceClickListener) {
        this.ICustomTabsCallbackStub = onPreferenceClickListener;
    }

    final void IsEnabledMessage(OnPreferenceChangeInternalListener onPreferenceChangeInternalListener) {
        this.ICustomTabsCallback_Parcel = onPreferenceChangeInternalListener;
    }

    public void IsEnabledMessage(int i) {
        this.ICustomTabsService = i;
    }

    public final boolean ICustomTabsService_Parcel() {
        return this.IPostMessageServiceStub;
    }

    public boolean ICustomTabsServiceStubProxy() {
        return this.IPostMessageServiceDefault;
    }

    public boolean IEngagementSignalsCallbackDefault() {
        return this.IEngagementSignalsCallbackDefault;
    }

    public boolean ICustomTabsCallbackStubProxy() {
        return this.ArtificialStackFrames && this.WakelockPlusApi && this.ICustomTabsServiceStubProxy;
    }

    public boolean ICustomTabsCallbackStub() {
        return this.ToggleMessageCompanion;
    }

    public final int ICustomTabsCallback_Parcel() {
        return this.ITrustedWebActivityCallbackStub;
    }

    public CharSequence ICustomTabsServiceDefault() {
        return this.IPostMessageService_Parcel;
    }

    public final SummaryProvider _BOUNDARY() {
        return this.ITrustedWebActivityCallbackDefault;
    }

    public PreferenceManager ICustomTabsCallback() {
        return this.IEngagementSignalsCallback_Parcel;
    }

    public PreferenceGroup _CREATION() {
        return this.IEngagementSignalsCallback;
    }

    public final int ICustomTabsCallbackDefault() {
        return this.ICustomTabsService;
    }

    public String WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this._CREATION;
    }

    public Intent WakelockPlusApiCompanioncodec2() {
        return this.ICustomTabsCallbackDefault;
    }

    long ColorUtilsCompanion() {
        return this._BOUNDARY;
    }

    public String WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    public Context WakelockPlusApi() {
        return this.ColorUtilsCompanion;
    }

    final void ToggleMessage() {
        this.ITrustedWebActivityCallback = false;
    }
}
