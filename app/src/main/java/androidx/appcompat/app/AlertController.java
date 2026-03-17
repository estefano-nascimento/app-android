package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.core.widget.NestedScrollView;
import com.dynatrace.android.callback.Callback;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class AlertController {
    Button ArtificialStackFrames;
    final int ColorUtils;
    ListAdapter FlutterError;
    Message ICustomTabsCallback;
    CharSequence ICustomTabsCallbackDefault;
    final AppCompatDialog ICustomTabsCallbackStubProxy;
    Handler ICustomTabsCallback_Parcel;
    Drawable ICustomTabsService;
    View ICustomTabsServiceDefault;
    ImageView ICustomTabsServiceStub;
    int ICustomTabsServiceStubProxy;
    CharSequence ICustomTabsService_Parcel;
    public ListView IEngagementSignalsCallback;
    int IEngagementSignalsCallbackDefault;
    NestedScrollView IEngagementSignalsCallbackStub;
    boolean IEngagementSignalsCallbackStubProxy;
    int IEngagementSignalsCallback_Parcel;
    int IPostMessageService;
    TextView IPostMessageServiceDefault;
    TextView IPostMessageServiceStub;
    CharSequence IPostMessageServiceStubProxy;
    int IPostMessageService_Parcel;
    public View ITrustedWebActivityCallback;
    public int ITrustedWebActivityCallbackDefault;
    int ITrustedWebActivityCallbackStubProxy;
    int ITrustedWebActivityCallback_Parcel;
    int ITrustedWebActivityService;
    final Window ITrustedWebActivityServiceDefault;
    Button IsEnabledMessage;
    int IsEnabledMessageCompanion;
    Message Messages_gKt;
    Drawable ToggleMessage;
    Button ToggleMessageCompanion;
    CharSequence WakelockPlusApi;
    CharSequence WakelockPlusApiCodec;
    Drawable WakelockPlusApiCompanion;
    int WakelockPlusApiCompanionExternalSyntheticLambda1;
    Message WakelockPlusApiCompanioncodec2;
    final Context _BOUNDARY;
    Drawable _CREATION;
    public boolean ITrustedWebActivityCallbackStub = false;
    int ICustomTabsCallbackStub = 0;
    int CoroutineDebuggingKt = -1;
    int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    final View.OnClickListener ColorUtilsCompanion = new View.OnClickListener() { // from class: androidx.appcompat.app.AlertController.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Callback.onClick_enter(view);
            try {
                if (view == AlertController.this.ArtificialStackFrames && AlertController.this.ICustomTabsCallback != null) {
                    messageObtain = Message.obtain(AlertController.this.ICustomTabsCallback);
                } else if (view == AlertController.this.IsEnabledMessage && AlertController.this.Messages_gKt != null) {
                    messageObtain = Message.obtain(AlertController.this.Messages_gKt);
                } else {
                    messageObtain = (view != AlertController.this.ToggleMessageCompanion || AlertController.this.WakelockPlusApiCompanioncodec2 == null) ? null : Message.obtain(AlertController.this.WakelockPlusApiCompanioncodec2);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                AlertController.this.ICustomTabsCallback_Parcel.obtainMessage(1, AlertController.this.ICustomTabsCallbackStubProxy).sendToTarget();
            } finally {
                Callback.onClick_exit();
            }
        }
    };

    static final class ButtonHandler extends Handler {
        private WeakReference<DialogInterface> FlutterError;

        public ButtonHandler(DialogInterface dialogInterface) {
            this.FlutterError = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == -3 || i == -2 || i == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.FlutterError.get(), message.what);
            } else if (i == 1) {
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    public AlertController(Context context, AppCompatDialog appCompatDialog, Window window) {
        this._BOUNDARY = context;
        this.ICustomTabsCallbackStubProxy = appCompatDialog;
        this.ITrustedWebActivityServiceDefault = window;
        this.ICustomTabsCallback_Parcel = new ButtonHandler(appCompatDialog);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R.styleable.IPostMessageService, R.attr.ICustomTabsCallbackDefault, 0);
        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getResourceId(R.styleable.IEngagementSignalsCallbackStubProxy, 0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ITrustedWebActivityCallback, 0);
        this.IEngagementSignalsCallbackDefault = typedArrayObtainStyledAttributes.getResourceId(R.styleable.IPostMessageServiceStubProxy, 0);
        this.IPostMessageService = typedArrayObtainStyledAttributes.getResourceId(R.styleable.IPostMessageServiceStub, 0);
        this.IEngagementSignalsCallback_Parcel = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ITrustedWebActivityService, 0);
        this.ICustomTabsServiceStubProxy = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ITrustedWebActivityCallbackDefault, 0);
        this.IEngagementSignalsCallbackStubProxy = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ITrustedWebActivityCallbackStub, true);
        this.ColorUtils = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.IPostMessageService_Parcel, 0);
        typedArrayObtainStyledAttributes.recycle();
        appCompatDialog.supportRequestWindowFeature(1);
    }

    static boolean FlutterError(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (FlutterError(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public final void IsEnabledMessageCompanion(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Drawable drawable) {
        Message messageObtainMessage = onClickListener != null ? this.ICustomTabsCallback_Parcel.obtainMessage(i, onClickListener) : null;
        if (i == -3) {
            this.WakelockPlusApiCodec = charSequence;
            this.WakelockPlusApiCompanioncodec2 = messageObtainMessage;
            this.WakelockPlusApiCompanion = drawable;
        } else if (i == -2) {
            this.WakelockPlusApi = charSequence;
            this.Messages_gKt = messageObtainMessage;
            this.ToggleMessage = drawable;
        } else {
            if (i != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.ICustomTabsCallbackDefault = charSequence;
            this.ICustomTabsCallback = messageObtainMessage;
            this._CREATION = drawable;
        }
    }

    public final void IsEnabledMessage(int i) {
        this.ICustomTabsService = null;
        this.ICustomTabsCallbackStub = i;
        ImageView imageView = this.ICustomTabsServiceStub;
        if (imageView != null) {
            if (i != 0) {
                imageView.setVisibility(0);
                this.ICustomTabsServiceStub.setImageResource(this.ICustomTabsCallbackStub);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    static ViewGroup IsEnabledMessageCompanion(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$2, reason: invalid class name */
    class AnonymousClass2 implements NestedScrollView.OnScrollChangeListener {
        final /* synthetic */ View ColorUtils;
        final /* synthetic */ View ColorUtilsCompanion;

        @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
        public final void FlutterError(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
            AlertController.IsEnabledMessage(nestedScrollView, this.ColorUtils, this.ColorUtilsCompanion);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ AlertController ColorUtils;
        final /* synthetic */ View ColorUtilsCompanion;
        final /* synthetic */ View IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            AlertController.IsEnabledMessage(this.ColorUtils.IEngagementSignalsCallbackStub, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$4, reason: invalid class name */
    class AnonymousClass4 implements AbsListView.OnScrollListener {
        final /* synthetic */ View ColorUtils;
        final /* synthetic */ View FlutterError;

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            AlertController.IsEnabledMessage(absListView, this.ColorUtils, this.FlutterError);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$5, reason: invalid class name */
    class AnonymousClass5 implements Runnable {
        final /* synthetic */ AlertController ColorUtilsCompanion;
        final /* synthetic */ View FlutterError;
        final /* synthetic */ View IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            AlertController.IsEnabledMessage(this.ColorUtilsCompanion.IEngagementSignalsCallback, this.FlutterError, this.IsEnabledMessageCompanion);
        }
    }

    static void IsEnabledMessage(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    static void IsEnabledMessageCompanion(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    public static class RecycleListView extends ListView {
        private final int IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatRegistrationCallback);
            this.IsEnabledMessage = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.MediaSessionCompatRegistrationCallbackHandler, -1);
            this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.MediaSessionCompatResultReceiverWrapper1, -1);
        }

        public void setHasDecor(boolean z, boolean z2) {
            if (z2 && z) {
                return;
            }
            setPadding(getPaddingLeft(), z ? getPaddingTop() : this.IsEnabledMessageCompanion, getPaddingRight(), z2 ? getPaddingBottom() : this.IsEnabledMessage);
        }
    }

    public static class AlertParams {
        public final Context ColorUtils;
        public ListAdapter ColorUtilsCompanion;
        public Drawable CoroutineDebuggingKt;
        public CharSequence ICustomTabsCallback;
        public String ICustomTabsCallbackDefault;
        public DialogInterface.OnCancelListener ICustomTabsCallbackStub;
        public CharSequence ICustomTabsCallbackStubProxy;
        public CharSequence ICustomTabsCallback_Parcel;
        public Drawable ICustomTabsService;
        public DialogInterface.OnClickListener ICustomTabsServiceDefault;
        public AdapterView.OnItemSelectedListener ICustomTabsServiceStub;
        public DialogInterface.OnDismissListener ICustomTabsServiceStubProxy;
        public DialogInterface.OnMultiChoiceClickListener ICustomTabsService_Parcel;
        public DialogInterface.OnClickListener IEngagementSignalsCallback;
        public DialogInterface.OnKeyListener IEngagementSignalsCallbackDefault;
        public CharSequence IEngagementSignalsCallbackStub;
        public DialogInterface.OnClickListener IEngagementSignalsCallbackStubProxy;
        public OnPrepareListViewListener IEngagementSignalsCallback_Parcel;
        public Drawable IPostMessageService;
        public int IPostMessageServiceStub;
        public CharSequence IPostMessageServiceStubProxy;
        public int IPostMessageService_Parcel;
        public int ITrustedWebActivityCallback;
        public View ITrustedWebActivityCallbackDefault;
        public int ITrustedWebActivityService;
        public int ITrustedWebActivityServiceDefault;
        public boolean[] IsEnabledMessage;
        public View Messages_gKt;
        public Cursor ToggleMessageCompanion;
        public Drawable WakelockPlusApi;
        public String WakelockPlusApiCodec;
        public boolean WakelockPlusApiCompanion;
        public boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
        public final LayoutInflater WakelockPlusApiCompanionExternalSyntheticLambda1;
        public boolean WakelockPlusApiCompanioncodec2;
        public DialogInterface.OnClickListener _BOUNDARY;
        public CharSequence[] _CREATION;
        public int ArtificialStackFrames = 0;
        public int ToggleMessage = 0;
        public boolean ITrustedWebActivityCallback_Parcel = false;
        public int FlutterError = -1;
        public boolean IPostMessageServiceDefault = true;
        public boolean IsEnabledMessageCompanion = true;

        public interface OnPrepareListViewListener {
        }

        public AlertParams(Context context) {
            this.ColorUtils = context;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (LayoutInflater) context.getSystemService("layout_inflater");
        }
    }

    static class CheckedItemAdapter extends ArrayAdapter<CharSequence> {
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }

        public CheckedItemAdapter(Context context, int i, CharSequence[] charSequenceArr) {
            super(context, i, android.R.id.text1, charSequenceArr);
        }
    }
}
