package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes2.dex */
public class AlertDialog extends AppCompatDialog implements DialogInterface {
    public final AlertController IsEnabledMessageCompanion;

    protected AlertDialog(Context context, int i) {
        super(context, FlutterError(context, i));
        this.IsEnabledMessageCompanion = new AlertController(getContext(), this, getWindow());
    }

    static int FlutterError(Context context, int i) {
        if (((i >>> 24) & 255) > 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr._BOUNDARY, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.IsEnabledMessageCompanion;
        alertController.IPostMessageServiceStubProxy = charSequence;
        TextView textView = alertController.IPostMessageServiceStub;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        super.onCreate(bundle);
        AlertController alertController = this.IsEnabledMessageCompanion;
        int i2 = alertController.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i2 == 0 || alertController.WakelockPlusApiCompanionExternalSyntheticLambda0 != 1) {
            i2 = alertController.IsEnabledMessageCompanion;
        }
        alertController.ICustomTabsCallbackStubProxy.setContentView(i2);
        View viewFindViewById3 = alertController.ITrustedWebActivityServiceDefault.findViewById(R.id.ICustomTabsService_Parcel);
        View viewFindViewById4 = viewFindViewById3.findViewById(R.id.ITrustedWebActivityServiceStubProxy);
        View viewFindViewById5 = viewFindViewById3.findViewById(R.id.WakelockPlusApiCodec);
        View viewFindViewById6 = viewFindViewById3.findViewById(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(R.id.ICustomTabsCallbackDefault);
        View viewInflate = alertController.ITrustedWebActivityCallback;
        if (viewInflate == null) {
            viewInflate = alertController.ITrustedWebActivityCallbackDefault != 0 ? LayoutInflater.from(alertController._BOUNDARY).inflate(alertController.ITrustedWebActivityCallbackDefault, viewGroup, false) : null;
        }
        boolean z = viewInflate != null;
        if (!z || !AlertController.FlutterError(viewInflate)) {
            alertController.ITrustedWebActivityServiceDefault.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) alertController.ITrustedWebActivityServiceDefault.findViewById(R.id.WakelockPlusApiCompanioncodec2);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (alertController.ITrustedWebActivityCallbackStub) {
                frameLayout.setPadding(alertController.ITrustedWebActivityService, alertController.ITrustedWebActivityCallback_Parcel, alertController.ITrustedWebActivityCallbackStubProxy, alertController.IPostMessageService_Parcel);
            }
            if (alertController.IEngagementSignalsCallback != null) {
                ((LinearLayoutCompat.LayoutParams) viewGroup.getLayoutParams()).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById7 = viewGroup.findViewById(R.id.ITrustedWebActivityServiceStubProxy);
        View viewFindViewById8 = viewGroup.findViewById(R.id.WakelockPlusApiCodec);
        View viewFindViewById9 = viewGroup.findViewById(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0);
        ViewGroup viewGroupIsEnabledMessageCompanion = AlertController.IsEnabledMessageCompanion(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupIsEnabledMessageCompanion2 = AlertController.IsEnabledMessageCompanion(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupIsEnabledMessageCompanion3 = AlertController.IsEnabledMessageCompanion(viewFindViewById9, viewFindViewById6);
        NestedScrollView nestedScrollView = (NestedScrollView) alertController.ITrustedWebActivityServiceDefault.findViewById(R.id.ICustomTabsServiceStubProxy);
        alertController.IEngagementSignalsCallbackStub = nestedScrollView;
        nestedScrollView.setFocusable(false);
        alertController.IEngagementSignalsCallbackStub.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupIsEnabledMessageCompanion2.findViewById(android.R.id.message);
        alertController.IPostMessageServiceDefault = textView;
        if (textView != null) {
            CharSequence charSequence = alertController.ICustomTabsService_Parcel;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.IEngagementSignalsCallbackStub.removeView(alertController.IPostMessageServiceDefault);
                if (alertController.IEngagementSignalsCallback != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.IEngagementSignalsCallbackStub.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(alertController.IEngagementSignalsCallbackStub);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(alertController.IEngagementSignalsCallback, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupIsEnabledMessageCompanion2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupIsEnabledMessageCompanion3.findViewById(android.R.id.button1);
        alertController.ArtificialStackFrames = button;
        button.setOnClickListener(alertController.ColorUtilsCompanion);
        if (TextUtils.isEmpty(alertController.ICustomTabsCallbackDefault) && alertController._CREATION == null) {
            alertController.ArtificialStackFrames.setVisibility(8);
            i = 0;
        } else {
            alertController.ArtificialStackFrames.setText(alertController.ICustomTabsCallbackDefault);
            Drawable drawable = alertController._CREATION;
            if (drawable != null) {
                int i3 = alertController.ColorUtils;
                drawable.setBounds(0, 0, i3, i3);
                alertController.ArtificialStackFrames.setCompoundDrawables(alertController._CREATION, null, null, null);
            }
            alertController.ArtificialStackFrames.setVisibility(0);
            i = 1;
        }
        Button button2 = (Button) viewGroupIsEnabledMessageCompanion3.findViewById(android.R.id.button2);
        alertController.IsEnabledMessage = button2;
        button2.setOnClickListener(alertController.ColorUtilsCompanion);
        if (TextUtils.isEmpty(alertController.WakelockPlusApi) && alertController.ToggleMessage == null) {
            alertController.IsEnabledMessage.setVisibility(8);
        } else {
            alertController.IsEnabledMessage.setText(alertController.WakelockPlusApi);
            Drawable drawable2 = alertController.ToggleMessage;
            if (drawable2 != null) {
                int i4 = alertController.ColorUtils;
                drawable2.setBounds(0, 0, i4, i4);
                alertController.IsEnabledMessage.setCompoundDrawables(alertController.ToggleMessage, null, null, null);
            }
            alertController.IsEnabledMessage.setVisibility(0);
            i |= 2;
        }
        Button button3 = (Button) viewGroupIsEnabledMessageCompanion3.findViewById(android.R.id.button3);
        alertController.ToggleMessageCompanion = button3;
        button3.setOnClickListener(alertController.ColorUtilsCompanion);
        if (TextUtils.isEmpty(alertController.WakelockPlusApiCodec) && alertController.WakelockPlusApiCompanion == null) {
            alertController.ToggleMessageCompanion.setVisibility(8);
        } else {
            alertController.ToggleMessageCompanion.setText(alertController.WakelockPlusApiCodec);
            Drawable drawable3 = alertController.WakelockPlusApiCompanion;
            if (drawable3 != null) {
                int i5 = alertController.ColorUtils;
                drawable3.setBounds(0, 0, i5, i5);
                alertController.ToggleMessageCompanion.setCompoundDrawables(alertController.WakelockPlusApiCompanion, null, null, null);
            }
            alertController.ToggleMessageCompanion.setVisibility(0);
            i |= 4;
        }
        Context context = alertController._BOUNDARY;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.WakelockPlusApiCompanionExternalSyntheticLambda0, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                AlertController.IsEnabledMessageCompanion(alertController.ArtificialStackFrames);
            } else if (i == 2) {
                AlertController.IsEnabledMessageCompanion(alertController.IsEnabledMessage);
            } else if (i == 4) {
                AlertController.IsEnabledMessageCompanion(alertController.ToggleMessageCompanion);
            }
        }
        if (i == 0) {
            viewGroupIsEnabledMessageCompanion3.setVisibility(8);
        }
        if (alertController.ICustomTabsServiceDefault != null) {
            viewGroupIsEnabledMessageCompanion.addView(alertController.ICustomTabsServiceDefault, 0, new ViewGroup.LayoutParams(-1, -2));
            alertController.ITrustedWebActivityServiceDefault.findViewById(R.id.ITrustedWebActivityServiceStub).setVisibility(8);
        } else {
            alertController.ICustomTabsServiceStub = (ImageView) alertController.ITrustedWebActivityServiceDefault.findViewById(android.R.id.icon);
            if ((!TextUtils.isEmpty(alertController.IPostMessageServiceStubProxy)) && alertController.IEngagementSignalsCallbackStubProxy) {
                TextView textView2 = (TextView) alertController.ITrustedWebActivityServiceDefault.findViewById(R.id.ArtificialStackFrames);
                alertController.IPostMessageServiceStub = textView2;
                textView2.setText(alertController.IPostMessageServiceStubProxy);
                int i6 = alertController.ICustomTabsCallbackStub;
                if (i6 != 0) {
                    alertController.ICustomTabsServiceStub.setImageResource(i6);
                } else {
                    Drawable drawable4 = alertController.ICustomTabsService;
                    if (drawable4 != null) {
                        alertController.ICustomTabsServiceStub.setImageDrawable(drawable4);
                    } else {
                        alertController.IPostMessageServiceStub.setPadding(alertController.ICustomTabsServiceStub.getPaddingLeft(), alertController.ICustomTabsServiceStub.getPaddingTop(), alertController.ICustomTabsServiceStub.getPaddingRight(), alertController.ICustomTabsServiceStub.getPaddingBottom());
                        alertController.ICustomTabsServiceStub.setVisibility(8);
                    }
                }
            } else {
                alertController.ITrustedWebActivityServiceDefault.findViewById(R.id.ITrustedWebActivityServiceStub).setVisibility(8);
                alertController.ICustomTabsServiceStub.setVisibility(8);
                viewGroupIsEnabledMessageCompanion.setVisibility(8);
            }
        }
        boolean z2 = (viewGroup == null || viewGroup.getVisibility() == 8) ? false : true;
        boolean z3 = (viewGroupIsEnabledMessageCompanion == null || viewGroupIsEnabledMessageCompanion.getVisibility() == 8) ? 0 : 1;
        boolean z4 = (viewGroupIsEnabledMessageCompanion3 == null || viewGroupIsEnabledMessageCompanion3.getVisibility() == 8) ? false : true;
        if (!z4 && viewGroupIsEnabledMessageCompanion2 != null && (viewFindViewById2 = viewGroupIsEnabledMessageCompanion2.findViewById(R.id.ITrustedWebActivityCallbackStubProxy)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z3 != 0) {
            NestedScrollView nestedScrollView2 = alertController.IEngagementSignalsCallbackStub;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById10 = (alertController.ICustomTabsService_Parcel == null && alertController.IEngagementSignalsCallback == null) ? null : viewGroupIsEnabledMessageCompanion.findViewById(R.id.INotificationSideChannel);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupIsEnabledMessageCompanion2 != null && (viewFindViewById = viewGroupIsEnabledMessageCompanion2.findViewById(R.id.ITrustedWebActivityCallback_Parcel)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = alertController.IEngagementSignalsCallback;
        if (listView instanceof AlertController.RecycleListView) {
            ((AlertController.RecycleListView) listView).setHasDecor(z3, z4);
        }
        if (!z2) {
            View view = alertController.IEngagementSignalsCallback;
            if (view == null) {
                view = alertController.IEngagementSignalsCallbackStub;
            }
            if (view != null) {
                int i7 = z3 | (z4 ? 2 : 0);
                View viewFindViewById11 = alertController.ITrustedWebActivityServiceDefault.findViewById(R.id.IEngagementSignalsCallback);
                View viewFindViewById12 = alertController.ITrustedWebActivityServiceDefault.findViewById(R.id.ICustomTabsServiceStub);
                ViewCompat.ColorUtils(view, i7, 3);
                if (viewFindViewById11 != null) {
                    viewGroupIsEnabledMessageCompanion2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupIsEnabledMessageCompanion2.removeView(viewFindViewById12);
                }
            }
        }
        ListView listView2 = alertController.IEngagementSignalsCallback;
        if (listView2 == null || (listAdapter = alertController.FlutterError) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i8 = alertController.CoroutineDebuggingKt;
        if (i8 >= 0) {
            listView2.setItemChecked(i8, true);
            listView2.setSelection(i8);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.IsEnabledMessageCompanion.IEngagementSignalsCallbackStub;
        if (nestedScrollView == null || !nestedScrollView.ColorUtilsCompanion(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.IsEnabledMessageCompanion.IEngagementSignalsCallbackStub;
        if (nestedScrollView == null || !nestedScrollView.ColorUtilsCompanion(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    public static class Builder {
        private final AlertController.AlertParams P;
        private final int mTheme;

        public Builder(Context context) {
            this(context, AlertDialog.FlutterError(context, 0));
        }

        public Builder(Context context, int i) {
            this.P = new AlertController.AlertParams(new ContextThemeWrapper(context, AlertDialog.FlutterError(context, i)));
            this.mTheme = i;
        }

        public Context getContext() {
            return this.P.ColorUtils;
        }

        public Builder setTitle(int i) {
            AlertController.AlertParams alertParams = this.P;
            alertParams.IPostMessageServiceStubProxy = alertParams.ColorUtils.getText(i);
            return this;
        }

        public Builder setTitle(CharSequence charSequence) {
            this.P.IPostMessageServiceStubProxy = charSequence;
            return this;
        }

        public Builder setCustomTitle(View view) {
            this.P.Messages_gKt = view;
            return this;
        }

        public Builder setMessage(int i) {
            AlertController.AlertParams alertParams = this.P;
            alertParams.ICustomTabsCallback = alertParams.ColorUtils.getText(i);
            return this;
        }

        public Builder setMessage(CharSequence charSequence) {
            this.P.ICustomTabsCallback = charSequence;
            return this;
        }

        public Builder setIcon(int i) {
            this.P.ArtificialStackFrames = i;
            return this;
        }

        public Builder setIcon(Drawable drawable) {
            this.P.WakelockPlusApi = drawable;
            return this;
        }

        public Builder setIconAttribute(int i) {
            TypedValue typedValue = new TypedValue();
            this.P.ColorUtils.getTheme().resolveAttribute(i, typedValue, true);
            this.P.ArtificialStackFrames = typedValue.resourceId;
            return this;
        }

        public Builder setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.P;
            alertParams.IEngagementSignalsCallbackStub = alertParams.ColorUtils.getText(i);
            this.P.IEngagementSignalsCallbackStubProxy = onClickListener;
            return this;
        }

        public Builder setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            this.P.IEngagementSignalsCallbackStub = charSequence;
            this.P.IEngagementSignalsCallbackStubProxy = onClickListener;
            return this;
        }

        public Builder setPositiveButtonIcon(Drawable drawable) {
            this.P.IPostMessageService = drawable;
            return this;
        }

        public Builder setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.P;
            alertParams.ICustomTabsCallbackStubProxy = alertParams.ColorUtils.getText(i);
            this.P._BOUNDARY = onClickListener;
            return this;
        }

        public Builder setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            this.P.ICustomTabsCallbackStubProxy = charSequence;
            this.P._BOUNDARY = onClickListener;
            return this;
        }

        public Builder setNegativeButtonIcon(Drawable drawable) {
            this.P.CoroutineDebuggingKt = drawable;
            return this;
        }

        public Builder setNeutralButton(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.P;
            alertParams.ICustomTabsCallback_Parcel = alertParams.ColorUtils.getText(i);
            this.P.ICustomTabsServiceDefault = onClickListener;
            return this;
        }

        public Builder setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            this.P.ICustomTabsCallback_Parcel = charSequence;
            this.P.ICustomTabsServiceDefault = onClickListener;
            return this;
        }

        public Builder setNeutralButtonIcon(Drawable drawable) {
            this.P.ICustomTabsService = drawable;
            return this;
        }

        public Builder setCancelable(boolean z) {
            this.P.IsEnabledMessageCompanion = z;
            return this;
        }

        public Builder setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
            this.P.ICustomTabsCallbackStub = onCancelListener;
            return this;
        }

        public Builder setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            this.P.ICustomTabsServiceStubProxy = onDismissListener;
            return this;
        }

        public Builder setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
            this.P.IEngagementSignalsCallbackDefault = onKeyListener;
            return this;
        }

        public Builder setItems(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.P;
            alertParams._CREATION = alertParams.ColorUtils.getResources().getTextArray(i);
            this.P.IEngagementSignalsCallback = onClickListener;
            return this;
        }

        public Builder setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            this.P._CREATION = charSequenceArr;
            this.P.IEngagementSignalsCallback = onClickListener;
            return this;
        }

        public Builder setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            this.P.ColorUtilsCompanion = listAdapter;
            this.P.IEngagementSignalsCallback = onClickListener;
            return this;
        }

        public Builder setCursor(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
            this.P.ToggleMessageCompanion = cursor;
            this.P.ICustomTabsCallbackDefault = str;
            this.P.IEngagementSignalsCallback = onClickListener;
            return this;
        }

        public Builder setMultiChoiceItems(int i, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.AlertParams alertParams = this.P;
            alertParams._CREATION = alertParams.ColorUtils.getResources().getTextArray(i);
            this.P.ICustomTabsService_Parcel = onMultiChoiceClickListener;
            this.P.IsEnabledMessage = zArr;
            this.P.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
            return this;
        }

        public Builder setMultiChoiceItems(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            this.P._CREATION = charSequenceArr;
            this.P.ICustomTabsService_Parcel = onMultiChoiceClickListener;
            this.P.IsEnabledMessage = zArr;
            this.P.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
            return this;
        }

        public Builder setMultiChoiceItems(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            this.P.ToggleMessageCompanion = cursor;
            this.P.ICustomTabsService_Parcel = onMultiChoiceClickListener;
            this.P.WakelockPlusApiCodec = str;
            this.P.ICustomTabsCallbackDefault = str2;
            this.P.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
            return this;
        }

        public Builder setSingleChoiceItems(int i, int i2, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.P;
            alertParams._CREATION = alertParams.ColorUtils.getResources().getTextArray(i);
            this.P.IEngagementSignalsCallback = onClickListener;
            this.P.FlutterError = i2;
            this.P.WakelockPlusApiCompanioncodec2 = true;
            return this;
        }

        public Builder setSingleChoiceItems(Cursor cursor, int i, String str, DialogInterface.OnClickListener onClickListener) {
            this.P.ToggleMessageCompanion = cursor;
            this.P.IEngagementSignalsCallback = onClickListener;
            this.P.FlutterError = i;
            this.P.ICustomTabsCallbackDefault = str;
            this.P.WakelockPlusApiCompanioncodec2 = true;
            return this;
        }

        public Builder setSingleChoiceItems(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
            this.P._CREATION = charSequenceArr;
            this.P.IEngagementSignalsCallback = onClickListener;
            this.P.FlutterError = i;
            this.P.WakelockPlusApiCompanioncodec2 = true;
            return this;
        }

        public Builder setSingleChoiceItems(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
            this.P.ColorUtilsCompanion = listAdapter;
            this.P.IEngagementSignalsCallback = onClickListener;
            this.P.FlutterError = i;
            this.P.WakelockPlusApiCompanioncodec2 = true;
            return this;
        }

        public Builder setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.P.ICustomTabsServiceStub = onItemSelectedListener;
            return this;
        }

        public Builder setView(int i) {
            this.P.ITrustedWebActivityCallbackDefault = null;
            this.P.IPostMessageServiceStub = i;
            this.P.ITrustedWebActivityCallback_Parcel = false;
            return this;
        }

        public Builder setView(View view) {
            this.P.ITrustedWebActivityCallbackDefault = view;
            this.P.IPostMessageServiceStub = 0;
            this.P.ITrustedWebActivityCallback_Parcel = false;
            return this;
        }

        @Deprecated
        public Builder setView(View view, int i, int i2, int i3, int i4) {
            this.P.ITrustedWebActivityCallbackDefault = view;
            this.P.IPostMessageServiceStub = 0;
            this.P.ITrustedWebActivityCallback_Parcel = true;
            this.P.ITrustedWebActivityCallback = i;
            this.P.ITrustedWebActivityServiceDefault = i2;
            this.P.ITrustedWebActivityService = i3;
            this.P.IPostMessageService_Parcel = i4;
            return this;
        }

        @Deprecated
        public Builder setInverseBackgroundForced(boolean z) {
            this.P.WakelockPlusApiCompanion = z;
            return this;
        }

        public Builder setRecycleOnMeasureEnabled(boolean z) {
            this.P.IPostMessageServiceDefault = z;
            return this;
        }

        public AlertDialog create() {
            int i;
            ListAdapter checkedItemAdapter;
            AlertDialog alertDialog = new AlertDialog(this.P.ColorUtils, this.mTheme);
            final AlertController.AlertParams alertParams = this.P;
            final AlertController alertController = alertDialog.IsEnabledMessageCompanion;
            View view = alertParams.Messages_gKt;
            if (view == null) {
                CharSequence charSequence = alertParams.IPostMessageServiceStubProxy;
                if (charSequence != null) {
                    alertController.IPostMessageServiceStubProxy = charSequence;
                    TextView textView = alertController.IPostMessageServiceStub;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = alertParams.WakelockPlusApi;
                if (drawable != null) {
                    alertController.ICustomTabsService = drawable;
                    alertController.ICustomTabsCallbackStub = 0;
                    ImageView imageView = alertController.ICustomTabsServiceStub;
                    if (imageView != null) {
                        if (drawable != null) {
                            imageView.setVisibility(0);
                            alertController.ICustomTabsServiceStub.setImageDrawable(drawable);
                        } else {
                            imageView.setVisibility(8);
                        }
                    }
                }
                int i2 = alertParams.ArtificialStackFrames;
                if (i2 != 0) {
                    alertController.IsEnabledMessage(i2);
                }
                int i3 = alertParams.ToggleMessage;
                if (i3 != 0) {
                    TypedValue typedValue = new TypedValue();
                    alertController._BOUNDARY.getTheme().resolveAttribute(i3, typedValue, true);
                    alertController.IsEnabledMessage(typedValue.resourceId);
                }
            } else {
                alertController.ICustomTabsServiceDefault = view;
            }
            CharSequence charSequence2 = alertParams.ICustomTabsCallback;
            if (charSequence2 != null) {
                alertController.ICustomTabsService_Parcel = charSequence2;
                TextView textView2 = alertController.IPostMessageServiceDefault;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = alertParams.IEngagementSignalsCallbackStub;
            if (charSequence3 != null || alertParams.IPostMessageService != null) {
                alertController.IsEnabledMessageCompanion(-1, charSequence3, alertParams.IEngagementSignalsCallbackStubProxy, alertParams.IPostMessageService);
            }
            CharSequence charSequence4 = alertParams.ICustomTabsCallbackStubProxy;
            if (charSequence4 != null || alertParams.CoroutineDebuggingKt != null) {
                alertController.IsEnabledMessageCompanion(-2, charSequence4, alertParams._BOUNDARY, alertParams.CoroutineDebuggingKt);
            }
            CharSequence charSequence5 = alertParams.ICustomTabsCallback_Parcel;
            if (charSequence5 != null || alertParams.ICustomTabsService != null) {
                alertController.IsEnabledMessageCompanion(-3, charSequence5, alertParams.ICustomTabsServiceDefault, alertParams.ICustomTabsService);
            }
            if (alertParams._CREATION != null || alertParams.ToggleMessageCompanion != null || alertParams.ColorUtilsCompanion != null) {
                final AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) alertParams.WakelockPlusApiCompanionExternalSyntheticLambda1.inflate(alertController.IEngagementSignalsCallbackDefault, (ViewGroup) null);
                if (!alertParams.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    if (alertParams.WakelockPlusApiCompanioncodec2) {
                        i = alertController.IEngagementSignalsCallback_Parcel;
                    } else {
                        i = alertController.ICustomTabsServiceStubProxy;
                    }
                    if (alertParams.ToggleMessageCompanion != null) {
                        checkedItemAdapter = new SimpleCursorAdapter(alertParams.ColorUtils, i, alertParams.ToggleMessageCompanion, new String[]{alertParams.ICustomTabsCallbackDefault}, new int[]{android.R.id.text1});
                    } else {
                        checkedItemAdapter = alertParams.ColorUtilsCompanion;
                        if (checkedItemAdapter == null) {
                            checkedItemAdapter = new AlertController.CheckedItemAdapter(alertParams.ColorUtils, i, alertParams._CREATION);
                        }
                    }
                } else if (alertParams.ToggleMessageCompanion == null) {
                    final Context context = alertParams.ColorUtils;
                    final int i4 = alertController.IPostMessageService;
                    final CharSequence[] charSequenceArr = alertParams._CREATION;
                    checkedItemAdapter = new ArrayAdapter<CharSequence>(context, i4, charSequenceArr) { // from class: androidx.appcompat.app.AlertController.AlertParams.1
                        final /* synthetic */ RecycleListView IsEnabledMessage;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(final Context context2, final int i42, final CharSequence[] charSequenceArr2, final RecycleListView recycleListView2) {
                            super(context2, i42, android.R.id.text1, charSequenceArr2);
                            recycleListView = recycleListView2;
                        }

                        @Override // android.widget.ArrayAdapter, android.widget.Adapter
                        public View getView(int i5, View view2, ViewGroup viewGroup) {
                            View view3 = super.getView(i5, view2, viewGroup);
                            if (AlertParams.this.IsEnabledMessage != null && AlertParams.this.IsEnabledMessage[i5]) {
                                recycleListView.setItemChecked(i5, true);
                            }
                            return view3;
                        }
                    };
                } else {
                    final Context context2 = alertParams.ColorUtils;
                    final Cursor cursor = alertParams.ToggleMessageCompanion;
                    checkedItemAdapter = new CursorAdapter(context2, cursor, recycleListView2, alertController) { // from class: androidx.appcompat.app.AlertController.AlertParams.2
                        final /* synthetic */ RecycleListView ColorUtils;
                        private final int ColorUtilsCompanion;
                        private final int FlutterError;
                        final /* synthetic */ AlertController IsEnabledMessage;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass2(final Context context22, final Cursor cursor2, final RecycleListView recycleListView2, final AlertController alertController2) {
                            super(context22, cursor2, false);
                            this.ColorUtils = recycleListView2;
                            this.IsEnabledMessage = alertController2;
                            Cursor cursor3 = getCursor();
                            this.ColorUtilsCompanion = cursor3.getColumnIndexOrThrow(AlertParams.this.ICustomTabsCallbackDefault);
                            this.FlutterError = cursor3.getColumnIndexOrThrow(AlertParams.this.WakelockPlusApiCodec);
                        }

                        @Override // android.widget.CursorAdapter
                        public void bindView(View view2, Context context3, Cursor cursor2) {
                            ((CheckedTextView) view2.findViewById(android.R.id.text1)).setText(cursor2.getString(this.ColorUtilsCompanion));
                            this.ColorUtils.setItemChecked(cursor2.getPosition(), cursor2.getInt(this.FlutterError) == 1);
                        }

                        @Override // android.widget.CursorAdapter
                        public View newView(Context context3, Cursor cursor2, ViewGroup viewGroup) {
                            return AlertParams.this.WakelockPlusApiCompanionExternalSyntheticLambda1.inflate(this.IsEnabledMessage.IPostMessageService, viewGroup, false);
                        }
                    };
                }
                AlertController.AlertParams.OnPrepareListViewListener onPrepareListViewListener = alertParams.IEngagementSignalsCallback_Parcel;
                alertController2.FlutterError = checkedItemAdapter;
                alertController2.CoroutineDebuggingKt = alertParams.FlutterError;
                if (alertParams.IEngagementSignalsCallback != null) {
                    recycleListView2.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.app.AlertController.AlertParams.3
                        final /* synthetic */ AlertController IsEnabledMessage;

                        AnonymousClass3(final AlertController alertController2) {
                            alertController = alertController2;
                        }

                        @Override // android.widget.AdapterView.OnItemClickListener
                        public void onItemClick(AdapterView<?> adapterView, View view2, int i5, long j) {
                            Callback.onItemClick_enter(view2, i5);
                            try {
                                AlertParams.this.IEngagementSignalsCallback.onClick(alertController.ICustomTabsCallbackStubProxy, i5);
                                if (!AlertParams.this.WakelockPlusApiCompanioncodec2) {
                                    alertController.ICustomTabsCallbackStubProxy.dismiss();
                                }
                            } finally {
                                Callback.onItemClick_exit();
                            }
                        }
                    });
                } else if (alertParams.ICustomTabsService_Parcel != null) {
                    recycleListView2.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.app.AlertController.AlertParams.4
                        final /* synthetic */ RecycleListView IsEnabledMessage;
                        final /* synthetic */ AlertController IsEnabledMessageCompanion;

                        AnonymousClass4(final RecycleListView recycleListView2, final AlertController alertController2) {
                            recycleListView = recycleListView2;
                            alertController = alertController2;
                        }

                        @Override // android.widget.AdapterView.OnItemClickListener
                        public void onItemClick(AdapterView<?> adapterView, View view2, int i5, long j) {
                            Callback.onItemClick_enter(view2, i5);
                            try {
                                if (AlertParams.this.IsEnabledMessage != null) {
                                    AlertParams.this.IsEnabledMessage[i5] = recycleListView.isItemChecked(i5);
                                }
                                AlertParams.this.ICustomTabsService_Parcel.onClick(alertController.ICustomTabsCallbackStubProxy, i5, recycleListView.isItemChecked(i5));
                            } finally {
                                Callback.onItemClick_exit();
                            }
                        }
                    });
                }
                AdapterView.OnItemSelectedListener onItemSelectedListener = alertParams.ICustomTabsServiceStub;
                if (onItemSelectedListener != null) {
                    recycleListView2.setOnItemSelectedListener(onItemSelectedListener);
                }
                if (alertParams.WakelockPlusApiCompanioncodec2) {
                    recycleListView2.setChoiceMode(1);
                } else if (alertParams.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    recycleListView2.setChoiceMode(2);
                }
                alertController2.IEngagementSignalsCallback = recycleListView2;
            }
            View view2 = alertParams.ITrustedWebActivityCallbackDefault;
            if (view2 == null) {
                int i5 = alertParams.IPostMessageServiceStub;
                if (i5 != 0) {
                    alertController2.ITrustedWebActivityCallback = null;
                    alertController2.ITrustedWebActivityCallbackDefault = i5;
                    alertController2.ITrustedWebActivityCallbackStub = false;
                }
            } else if (alertParams.ITrustedWebActivityCallback_Parcel) {
                int i6 = alertParams.ITrustedWebActivityCallback;
                int i7 = alertParams.ITrustedWebActivityServiceDefault;
                int i8 = alertParams.ITrustedWebActivityService;
                int i9 = alertParams.IPostMessageService_Parcel;
                alertController2.ITrustedWebActivityCallback = view2;
                alertController2.ITrustedWebActivityCallbackDefault = 0;
                alertController2.ITrustedWebActivityCallbackStub = true;
                alertController2.ITrustedWebActivityService = i6;
                alertController2.ITrustedWebActivityCallback_Parcel = i7;
                alertController2.ITrustedWebActivityCallbackStubProxy = i8;
                alertController2.IPostMessageService_Parcel = i9;
            } else {
                alertController2.ITrustedWebActivityCallback = view2;
                alertController2.ITrustedWebActivityCallbackDefault = 0;
                alertController2.ITrustedWebActivityCallbackStub = false;
            }
            alertDialog.setCancelable(this.P.IsEnabledMessageCompanion);
            if (this.P.IsEnabledMessageCompanion) {
                alertDialog.setCanceledOnTouchOutside(true);
            }
            alertDialog.setOnCancelListener(this.P.ICustomTabsCallbackStub);
            alertDialog.setOnDismissListener(this.P.ICustomTabsServiceStubProxy);
            if (this.P.IEngagementSignalsCallbackDefault != null) {
                alertDialog.setOnKeyListener(this.P.IEngagementSignalsCallbackDefault);
            }
            return alertDialog;
        }

        public AlertDialog show() {
            AlertDialog alertDialogCreate = create();
            alertDialogCreate.show();
            return alertDialogCreate;
        }
    }
}
