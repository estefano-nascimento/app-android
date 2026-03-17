package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.StateSet;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes2.dex */
public class MotionScene {
    float ColorUtils;
    float ColorUtilsCompanion;
    int FlutterError;
    private MotionEvent ICustomTabsCallback;
    private int ICustomTabsCallbackDefault;
    boolean IsEnabledMessage;
    Transition IsEnabledMessageCompanion;
    StateSet ToggleMessageCompanion;
    private Transition WakelockPlusApiCompanionExternalSyntheticLambda0;
    private MotionLayout.MotionTracker _BOUNDARY;
    private final MotionLayout _CREATION;
    private boolean ArtificialStackFrames = false;
    ArrayList<Transition> Messages_gKt = new ArrayList<>();
    private ArrayList<Transition> WakelockPlusApiCompanion = new ArrayList<>();
    private SparseArray<ConstraintSet> WakelockPlusApiCompanionExternalSyntheticLambda1 = new SparseArray<>();
    private HashMap<String, Integer> WakelockPlusApi = new HashMap<>();
    private SparseIntArray WakelockPlusApiCodec = new SparseIntArray();
    private boolean ToggleMessage = false;
    private boolean WakelockPlusApiCompanioncodec2 = false;
    private boolean CoroutineDebuggingKt = false;

    public final void ColorUtils(MotionLayout motionLayout, int i) {
        for (Transition transition : this.Messages_gKt) {
            if (transition.ToggleMessageCompanion.size() > 0) {
                Iterator it = transition.ToggleMessageCompanion.iterator();
                while (it.hasNext()) {
                    ((Transition.TransitionOnClick) it.next()).FlutterError(motionLayout);
                }
            }
        }
        for (Transition transition2 : this.WakelockPlusApiCompanion) {
            if (transition2.ToggleMessageCompanion.size() > 0) {
                Iterator it2 = transition2.ToggleMessageCompanion.iterator();
                while (it2.hasNext()) {
                    ((Transition.TransitionOnClick) it2.next()).FlutterError(motionLayout);
                }
            }
        }
        for (Transition transition3 : this.Messages_gKt) {
            if (transition3.ToggleMessageCompanion.size() > 0) {
                Iterator it3 = transition3.ToggleMessageCompanion.iterator();
                while (it3.hasNext()) {
                    ((Transition.TransitionOnClick) it3.next()).IsEnabledMessage(motionLayout, i, transition3);
                }
            }
        }
        for (Transition transition4 : this.WakelockPlusApiCompanion) {
            if (transition4.ToggleMessageCompanion.size() > 0) {
                Iterator it4 = transition4.ToggleMessageCompanion.iterator();
                while (it4.hasNext()) {
                    ((Transition.TransitionOnClick) it4.next()).IsEnabledMessage(motionLayout, i, transition4);
                }
            }
        }
    }

    public final void IsEnabledMessageCompanion(boolean z) {
        this.IsEnabledMessage = z;
        Transition transition = this.IsEnabledMessageCompanion;
        if (transition == null || transition.Messages_gKt == null) {
            return;
        }
        this.IsEnabledMessageCompanion.Messages_gKt.ColorUtilsCompanion(this.IsEnabledMessage);
    }

    public static class Transition {
        private int ArtificialStackFrames;
        int ColorUtils;
        int ColorUtilsCompanion;
        boolean FlutterError;
        private float ICustomTabsCallback;
        int IsEnabledMessage;
        int IsEnabledMessageCompanion;
        TouchResponse Messages_gKt;
        int ToggleMessage;
        ArrayList<TransitionOnClick> ToggleMessageCompanion;
        private int WakelockPlusApi;
        private ArrayList<KeyFrames> WakelockPlusApiCodec;
        int WakelockPlusApiCompanion;
        private String WakelockPlusApiCompanionExternalSyntheticLambda0;
        private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
        private int WakelockPlusApiCompanioncodec2;
        private int _BOUNDARY;
        private final MotionScene _CREATION;

        static class TransitionOnClick implements View.OnClickListener {
            int FlutterError;
            private final Transition IsEnabledMessage;
            int IsEnabledMessageCompanion;

            public TransitionOnClick(Context context, Transition transition, XmlPullParser xmlPullParser) {
                this.FlutterError = -1;
                this.IsEnabledMessageCompanion = 17;
                this.IsEnabledMessage = transition;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.PredictiveBackHandlerKtPredictiveBackHandler21);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i = 0; i < indexCount; i++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i);
                    if (index == R.styleable.PredictiveBackHandlerKt) {
                        this.FlutterError = typedArrayObtainStyledAttributes.getResourceId(index, this.FlutterError);
                    } else if (index == R.styleable.OnBackInstancejob1) {
                        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getInt(index, this.IsEnabledMessageCompanion);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            public final void IsEnabledMessage(MotionLayout motionLayout, int i, Transition transition) {
                int i2 = this.FlutterError;
                View viewFindViewById = motionLayout;
                if (i2 != -1) {
                    viewFindViewById = motionLayout.findViewById(i2);
                }
                if (viewFindViewById == null) {
                    return;
                }
                int i3 = transition.IsEnabledMessage;
                int i4 = transition.ColorUtils;
                if (i3 == -1) {
                    viewFindViewById.setOnClickListener(this);
                    return;
                }
                int i5 = this.IsEnabledMessageCompanion;
                int i6 = i5 & 1;
                boolean z = false;
                boolean z2 = i6 != 0 && i == i3;
                boolean z3 = (i5 & 256) != 0 && i == i3;
                boolean z4 = i6 != 0 && i == i3;
                boolean z5 = (i5 & 16) != 0 && i == i4;
                if ((i5 & 4096) != 0 && i == i4) {
                    z = true;
                }
                if ((z2 | z3 | z4 | z5) || z) {
                    viewFindViewById.setOnClickListener(this);
                }
            }

            public final void FlutterError(MotionLayout motionLayout) {
                View viewFindViewById;
                int i = this.FlutterError;
                if (i == -1 || (viewFindViewById = motionLayout.findViewById(i)) == null) {
                    return;
                }
                viewFindViewById.setOnClickListener(null);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Callback.onClick_enter(view);
                try {
                    MotionLayout motionLayout = this.IsEnabledMessage._CREATION._CREATION;
                    if (motionLayout.WakelockPlusApiCompanioncodec2) {
                        if (this.IsEnabledMessage.IsEnabledMessage != -1) {
                            Transition transition = this.IsEnabledMessage._CREATION.IsEnabledMessageCompanion;
                            int i = this.IsEnabledMessageCompanion;
                            boolean z = false;
                            boolean z2 = ((i & 1) == 0 && (i & 256) == 0) ? false : true;
                            boolean z3 = ((i & 16) == 0 && (i & 4096) == 0) ? false : true;
                            if (z2 && z3) {
                                Transition transition2 = this.IsEnabledMessage._CREATION.IsEnabledMessageCompanion;
                                Transition transition3 = this.IsEnabledMessage;
                                if (transition2 != transition3) {
                                    motionLayout.ColorUtils(transition3);
                                }
                                if (motionLayout.ColorUtilsCompanion == motionLayout.WakelockPlusApi || motionLayout.IEngagementSignalsCallbackStubProxy > 0.5f) {
                                    z2 = false;
                                    z = true;
                                }
                            } else {
                                z = z3;
                            }
                            Transition transition4 = this.IsEnabledMessage;
                            if (transition4 != transition) {
                                int i2 = transition4.ColorUtils;
                                int i3 = this.IsEnabledMessage.IsEnabledMessage;
                                if (i3 == -1) {
                                    if (motionLayout.ColorUtilsCompanion == i2) {
                                    }
                                } else if (motionLayout.ColorUtilsCompanion == i3 || motionLayout.ColorUtilsCompanion == i2) {
                                }
                                return;
                            }
                            if (z2 && (this.IsEnabledMessageCompanion & 1) != 0) {
                                motionLayout.ColorUtils(this.IsEnabledMessage);
                                motionLayout.ColorUtilsCompanion(1.0f);
                            } else if (z && (this.IsEnabledMessageCompanion & 16) != 0) {
                                motionLayout.ColorUtils(this.IsEnabledMessage);
                                motionLayout.ColorUtilsCompanion(0.0f);
                            } else if (z2 && (this.IsEnabledMessageCompanion & 256) != 0) {
                                motionLayout.ColorUtils(this.IsEnabledMessage);
                                motionLayout.setProgress(1.0f);
                            } else if (z && (this.IsEnabledMessageCompanion & 4096) != 0) {
                                motionLayout.ColorUtils(this.IsEnabledMessage);
                                motionLayout.setProgress(0.0f);
                            }
                            return;
                        }
                        int i4 = motionLayout.ColorUtilsCompanion;
                        if (i4 == -1) {
                            motionLayout.IsEnabledMessageCompanion(this.IsEnabledMessage.ColorUtils);
                            return;
                        }
                        Transition transition5 = new Transition(this.IsEnabledMessage._CREATION, this.IsEnabledMessage);
                        transition5.IsEnabledMessage = i4;
                        transition5.ColorUtils = this.IsEnabledMessage.ColorUtils;
                        motionLayout.ColorUtils(transition5);
                        motionLayout.ColorUtilsCompanion(1.0f);
                    }
                } finally {
                    Callback.onClick_exit();
                }
            }
        }

        Transition(MotionScene motionScene, Transition transition) {
            this.ArtificialStackFrames = -1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
            this.ColorUtils = -1;
            this.IsEnabledMessage = -1;
            this.WakelockPlusApi = 0;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
            this.WakelockPlusApiCompanioncodec2 = -1;
            this.ColorUtilsCompanion = 400;
            this.ICustomTabsCallback = 0.0f;
            this.WakelockPlusApiCodec = new ArrayList<>();
            this.Messages_gKt = null;
            this.ToggleMessageCompanion = new ArrayList<>();
            this.IsEnabledMessageCompanion = 0;
            this.FlutterError = false;
            this._BOUNDARY = -1;
            this.ToggleMessage = 0;
            this.WakelockPlusApiCompanion = 0;
            this._CREATION = motionScene;
            if (transition != null) {
                this._BOUNDARY = transition._BOUNDARY;
                this.WakelockPlusApi = transition.WakelockPlusApi;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = transition.WakelockPlusApiCompanionExternalSyntheticLambda0;
                this.WakelockPlusApiCompanioncodec2 = transition.WakelockPlusApiCompanioncodec2;
                this.ColorUtilsCompanion = transition.ColorUtilsCompanion;
                this.WakelockPlusApiCodec = transition.WakelockPlusApiCodec;
                this.ICustomTabsCallback = transition.ICustomTabsCallback;
                this.ToggleMessage = transition.ToggleMessage;
            }
        }

        Transition(MotionScene motionScene, Context context, XmlPullParser xmlPullParser) {
            this.ArtificialStackFrames = -1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
            this.ColorUtils = -1;
            this.IsEnabledMessage = -1;
            this.WakelockPlusApi = 0;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
            this.WakelockPlusApiCompanioncodec2 = -1;
            this.ColorUtilsCompanion = 400;
            this.ICustomTabsCallback = 0.0f;
            this.WakelockPlusApiCodec = new ArrayList<>();
            this.Messages_gKt = null;
            this.ToggleMessageCompanion = new ArrayList<>();
            this.IsEnabledMessageCompanion = 0;
            this.FlutterError = false;
            this._BOUNDARY = -1;
            this.ToggleMessage = 0;
            this.WakelockPlusApiCompanion = 0;
            this.ColorUtilsCompanion = motionScene.FlutterError;
            this.ToggleMessage = motionScene.ICustomTabsCallbackDefault;
            this._CREATION = motionScene;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.ActivityResultRegistrygenerateRandomNumber1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ActivityResultRegistryregister3) {
                    this.ColorUtils = typedArrayObtainStyledAttributes.getResourceId(index, this.ColorUtils);
                    if (TtmlNode.TAG_LAYOUT.equals(context.getResources().getResourceTypeName(this.ColorUtils))) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        constraintSet.ColorUtils(context, this.ColorUtils);
                        motionScene.WakelockPlusApiCompanionExternalSyntheticLambda1.append(this.ColorUtils, constraintSet);
                    }
                } else if (index == R.styleable.ActivityResultRegistryOwner) {
                    this.IsEnabledMessage = typedArrayObtainStyledAttributes.getResourceId(index, this.IsEnabledMessage);
                    if (TtmlNode.TAG_LAYOUT.equals(context.getResources().getResourceTypeName(this.IsEnabledMessage))) {
                        ConstraintSet constraintSet2 = new ConstraintSet();
                        constraintSet2.ColorUtils(context, this.IsEnabledMessage);
                        motionScene.WakelockPlusApiCompanionExternalSyntheticLambda1.append(this.IsEnabledMessage, constraintSet2);
                    }
                } else if (index == R.styleable.IntentSenderRequestBuilder) {
                    TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(index);
                    if (typedValuePeekValue.type == 1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.WakelockPlusApiCompanioncodec2 = resourceId;
                        if (resourceId != -1) {
                            this.WakelockPlusApi = -2;
                        }
                    } else if (typedValuePeekValue.type == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = string;
                        if (string.indexOf("/") > 0) {
                            this.WakelockPlusApiCompanioncodec2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.WakelockPlusApi = -2;
                        } else {
                            this.WakelockPlusApi = -1;
                        }
                    } else {
                        this.WakelockPlusApi = typedArrayObtainStyledAttributes.getInteger(index, this.WakelockPlusApi);
                    }
                } else if (index == R.styleable.getFlagsValues) {
                    this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getInt(index, this.ColorUtilsCompanion);
                } else if (index == R.styleable.getFlagsMask) {
                    this.ICustomTabsCallback = typedArrayObtainStyledAttributes.getFloat(index, this.ICustomTabsCallback);
                } else if (index == R.styleable.IntentSenderRequest) {
                    this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getInteger(index, this.IsEnabledMessageCompanion);
                } else if (index == R.styleable.ActivityResultRegistryregister2) {
                    this.ArtificialStackFrames = typedArrayObtainStyledAttributes.getResourceId(index, this.ArtificialStackFrames);
                } else if (index == R.styleable.IntentSenderRequestCompanion) {
                    this.FlutterError = typedArrayObtainStyledAttributes.getBoolean(index, this.FlutterError);
                } else if (index == R.styleable.getIntentSender) {
                    this._BOUNDARY = typedArrayObtainStyledAttributes.getInteger(index, -1);
                } else if (index == R.styleable.getFillInIntent) {
                    this.ToggleMessage = typedArrayObtainStyledAttributes.getInteger(index, 0);
                } else if (index == R.styleable.IntentSenderRequestBuilderFlag) {
                    this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getInteger(index, 0);
                }
            }
            if (this.IsEnabledMessage == -1) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00c6  */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.content.res.XmlResourceParser, org.xmlpull.v1.XmlPullParser] */
    /* JADX WARN: Type inference failed for: r6v16, types: [androidx.constraintlayout.widget.ConstraintSet, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [int] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    MotionScene(android.content.Context r17, androidx.constraintlayout.motion.widget.MotionLayout r18, int r19) {
        /*
            Method dump skipped, instruction units count: 614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionScene.<init>(android.content.Context, androidx.constraintlayout.motion.widget.MotionLayout, int):void");
    }

    private int ColorUtilsCompanion(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.ToggleMessage) {
                PrintStream printStream = System.out;
                StringBuilder sb = new StringBuilder("id getMap res = ");
                sb.append(identifier);
                printStream.println(sb.toString());
            }
        } else {
            identifier = -1;
        }
        return (identifier != -1 || str == null || str.length() <= 1) ? identifier : Integer.parseInt(str.substring(1));
    }

    final ConstraintSet ColorUtils(int i) {
        int iIsEnabledMessage;
        if (this.ToggleMessage) {
            PrintStream printStream = System.out;
            StringBuilder sb = new StringBuilder("id ");
            sb.append(i);
            printStream.println(sb.toString());
            PrintStream printStream2 = System.out;
            StringBuilder sb2 = new StringBuilder("size ");
            sb2.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1.size());
            printStream2.println(sb2.toString());
        }
        StateSet stateSet = this.ToggleMessageCompanion;
        if (stateSet != null && (iIsEnabledMessage = stateSet.IsEnabledMessage(i, -1.0f, -1.0f)) != -1) {
            i = iIsEnabledMessage;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(i) == null) {
            Debug.ColorUtils(this._CREATION.getContext(), i);
            SparseArray<ConstraintSet> sparseArray = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            return sparseArray.get(sparseArray.keyAt(0));
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(i);
    }

    public final void ColorUtils(MotionController motionController) {
        Transition transition = this.IsEnabledMessageCompanion;
        if (transition != null) {
            Iterator it = transition.WakelockPlusApiCodec.iterator();
            while (it.hasNext()) {
                ((KeyFrames) it.next()).ColorUtils(motionController);
            }
        } else {
            Transition transition2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (transition2 != null) {
                Iterator it2 = transition2.WakelockPlusApiCodec.iterator();
                while (it2.hasNext()) {
                    ((KeyFrames) it2.next()).ColorUtils(motionController);
                }
            }
        }
    }

    final boolean ColorUtilsCompanion() {
        Iterator<Transition> it = this.Messages_gKt.iterator();
        while (it.hasNext()) {
            if (it.next().Messages_gKt != null) {
                return true;
            }
        }
        Transition transition = this.IsEnabledMessageCompanion;
        return (transition == null || transition.Messages_gKt == null) ? false : true;
    }

    final void IsEnabledMessage(MotionEvent motionEvent, int i, MotionLayout motionLayout) {
        MotionLayout.MotionTracker motionTracker;
        char c;
        char c2;
        int i2;
        char c3;
        char c4;
        char c5;
        char c6;
        float f;
        View viewFindViewById;
        RectF rectF;
        MotionEvent motionEvent2;
        Transition transition;
        int iIsEnabledMessage;
        RectF rectFFlutterError;
        RectF rectF2 = new RectF();
        if (this._BOUNDARY == null) {
            this._BOUNDARY = MotionLayout.IsEnabledMessageCompanion();
        }
        this._BOUNDARY.ColorUtilsCompanion(motionEvent);
        if (i != -1) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.ColorUtilsCompanion = motionEvent.getRawX();
                this.ColorUtils = motionEvent.getRawY();
                this.ICustomTabsCallback = motionEvent;
                this.WakelockPlusApiCompanioncodec2 = false;
                if (this.IsEnabledMessageCompanion.Messages_gKt != null) {
                    TouchResponse touchResponse = this.IsEnabledMessageCompanion.Messages_gKt;
                    MotionLayout motionLayout2 = this._CREATION;
                    int i3 = touchResponse.Messages_gKt;
                    if (i3 == -1 || (viewFindViewById = motionLayout2.findViewById(i3)) == null) {
                        rectF = null;
                    } else {
                        rectF2.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
                        rectF = rectF2;
                    }
                    if (rectF != null && !rectF.contains(this.ICustomTabsCallback.getX(), this.ICustomTabsCallback.getY())) {
                        this.ICustomTabsCallback = null;
                        this.WakelockPlusApiCompanioncodec2 = true;
                        return;
                    }
                    RectF rectFFlutterError2 = this.IsEnabledMessageCompanion.Messages_gKt.FlutterError(this._CREATION, rectF2);
                    this.CoroutineDebuggingKt = (rectFFlutterError2 == null || rectFFlutterError2.contains(this.ICustomTabsCallback.getX(), this.ICustomTabsCallback.getY())) ? false : true;
                    TouchResponse touchResponse2 = this.IsEnabledMessageCompanion.Messages_gKt;
                    float f2 = this.ColorUtilsCompanion;
                    float f3 = this.ColorUtils;
                    touchResponse2.ToggleMessage = f2;
                    touchResponse2.ToggleMessageCompanion = f3;
                    return;
                }
                return;
            }
            if (action == 2 && !this.WakelockPlusApiCompanioncodec2) {
                float rawY = motionEvent.getRawY() - this.ColorUtils;
                float rawX = motionEvent.getRawX() - this.ColorUtilsCompanion;
                if ((rawX == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && rawY == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) || (motionEvent2 = this.ICustomTabsCallback) == null) {
                    return;
                }
                if (i != -1) {
                    StateSet stateSet = this.ToggleMessageCompanion;
                    if (stateSet == null || (iIsEnabledMessage = stateSet.IsEnabledMessage(i, -1.0f, -1.0f)) == -1) {
                        iIsEnabledMessage = i;
                    }
                    ArrayList<Transition> arrayList = new ArrayList();
                    for (Transition transition2 : this.Messages_gKt) {
                        if (transition2.IsEnabledMessage == iIsEnabledMessage || transition2.ColorUtils == iIsEnabledMessage) {
                            arrayList.add(transition2);
                        }
                    }
                    RectF rectF3 = new RectF();
                    float f4 = 0.0f;
                    transition = null;
                    for (Transition transition3 : arrayList) {
                        if (!transition3.FlutterError && transition3.Messages_gKt != null) {
                            transition3.Messages_gKt.ColorUtilsCompanion(this.IsEnabledMessage);
                            RectF rectFFlutterError3 = transition3.Messages_gKt.FlutterError(this._CREATION, rectF3);
                            if ((rectFFlutterError3 == null || motionEvent2 == null || rectFFlutterError3.contains(motionEvent2.getX(), motionEvent2.getY())) && ((rectFFlutterError = transition3.Messages_gKt.FlutterError(this._CREATION, rectF3)) == null || motionEvent2 == null || rectFFlutterError.contains(motionEvent2.getX(), motionEvent2.getY()))) {
                                TouchResponse touchResponse3 = transition3.Messages_gKt;
                                float f5 = (transition3.ColorUtils == i ? -1.0f : 1.1f) * ((touchResponse3.CoroutineDebuggingKt * rawX) + (touchResponse3._BOUNDARY * rawY));
                                if (f5 > f4) {
                                    f4 = f5;
                                    transition = transition3;
                                }
                            }
                        }
                    }
                } else {
                    transition = this.IsEnabledMessageCompanion;
                }
                if (transition != null) {
                    motionLayout.ColorUtils(transition);
                    RectF rectFFlutterError4 = this.IsEnabledMessageCompanion.Messages_gKt.FlutterError(this._CREATION, rectF2);
                    this.CoroutineDebuggingKt = (rectFFlutterError4 == null || rectFFlutterError4.contains(this.ICustomTabsCallback.getX(), this.ICustomTabsCallback.getY())) ? false : true;
                    TouchResponse touchResponse4 = this.IsEnabledMessageCompanion.Messages_gKt;
                    float f6 = this.ColorUtilsCompanion;
                    float f7 = this.ColorUtils;
                    touchResponse4.ToggleMessage = f6;
                    touchResponse4.ToggleMessageCompanion = f7;
                    touchResponse4.ColorUtilsCompanion = false;
                }
            }
        }
        if (this.WakelockPlusApiCompanioncodec2) {
            return;
        }
        Transition transition4 = this.IsEnabledMessageCompanion;
        if (transition4 != null && transition4.Messages_gKt != null && !this.CoroutineDebuggingKt) {
            TouchResponse touchResponse5 = this.IsEnabledMessageCompanion.Messages_gKt;
            MotionLayout.MotionTracker motionTracker2 = this._BOUNDARY;
            motionTracker2.ColorUtilsCompanion(motionEvent);
            int action2 = motionEvent.getAction();
            if (action2 == 0) {
                touchResponse5.ToggleMessage = motionEvent.getRawX();
                touchResponse5.ToggleMessageCompanion = motionEvent.getRawY();
                touchResponse5.ColorUtilsCompanion = false;
            } else if (action2 == 1) {
                touchResponse5.ColorUtilsCompanion = false;
                motionTracker2.ColorUtils();
                float fIsEnabledMessage = motionTracker2.IsEnabledMessage();
                float fColorUtilsCompanion = motionTracker2.ColorUtilsCompanion();
                float f8 = touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.IEngagementSignalsCallbackStubProxy;
                int i4 = touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda0;
                if (i4 != -1) {
                    touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(i4, f8, touchResponse5.ArtificialStackFrames, touchResponse5.ICustomTabsCallbackDefault, touchResponse5.ColorUtils);
                    c2 = 0;
                    c = 1;
                } else {
                    float fMin = Math.min(touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.getWidth(), touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.getHeight());
                    float[] fArr = touchResponse5.ColorUtils;
                    c = 1;
                    fArr[1] = touchResponse5._BOUNDARY * fMin;
                    c2 = 0;
                    fArr[0] = fMin * touchResponse5.CoroutineDebuggingKt;
                }
                float f9 = touchResponse5.CoroutineDebuggingKt;
                float[] fArr2 = touchResponse5.ColorUtils;
                float f10 = f9 != 0.0f ? fIsEnabledMessage / fArr2[c2] : fColorUtilsCompanion / fArr2[c];
                float f11 = !Float.isNaN(f10) ? (f10 / 3.0f) + f8 : f8;
                if (f11 != 0.0f && f11 != 1.0f && (i2 = touchResponse5.WakelockPlusApiCodec) != 3) {
                    touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(i2, ((double) f11) < 0.5d ? 0.0f : 1.0f, f10);
                    if (0.0f >= f8 || 1.0f <= f8) {
                        touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(MotionLayout.TransitionState.FINISHED);
                    }
                } else if (0.0f >= f11 || 1.0f <= f11) {
                    touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(MotionLayout.TransitionState.FINISHED);
                }
            } else if (action2 == 2) {
                float rawY2 = motionEvent.getRawY() - touchResponse5.ToggleMessageCompanion;
                float rawX2 = motionEvent.getRawX() - touchResponse5.ToggleMessage;
                if (Math.abs((touchResponse5.CoroutineDebuggingKt * rawX2) + (touchResponse5._BOUNDARY * rawY2)) > touchResponse5.IsEnabledMessage || touchResponse5.ColorUtilsCompanion) {
                    float f12 = touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.IEngagementSignalsCallbackStubProxy;
                    if (!touchResponse5.ColorUtilsCompanion) {
                        touchResponse5.ColorUtilsCompanion = true;
                        touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.setProgress(f12);
                    }
                    int i5 = touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    if (i5 != -1) {
                        touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(i5, f12, touchResponse5.ArtificialStackFrames, touchResponse5.ICustomTabsCallbackDefault, touchResponse5.ColorUtils);
                        c4 = 0;
                        c3 = 1;
                    } else {
                        float fMin2 = Math.min(touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.getWidth(), touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.getHeight());
                        float[] fArr3 = touchResponse5.ColorUtils;
                        c3 = 1;
                        fArr3[1] = touchResponse5._BOUNDARY * fMin2;
                        c4 = 0;
                        fArr3[0] = fMin2 * touchResponse5.CoroutineDebuggingKt;
                    }
                    float f13 = touchResponse5.CoroutineDebuggingKt;
                    float[] fArr4 = touchResponse5.ColorUtils;
                    if (Math.abs(((f13 * fArr4[c4]) + (touchResponse5._BOUNDARY * fArr4[c3])) * touchResponse5.FlutterError) < 0.01d) {
                        float[] fArr5 = touchResponse5.ColorUtils;
                        c5 = 0;
                        fArr5[0] = 0.01f;
                        c6 = 1;
                        fArr5[1] = 0.01f;
                    } else {
                        c5 = 0;
                        c6 = 1;
                    }
                    if (touchResponse5.CoroutineDebuggingKt != 0.0f) {
                        f = rawX2 / touchResponse5.ColorUtils[c5];
                    } else {
                        f = rawY2 / touchResponse5.ColorUtils[c6];
                    }
                    float fMax = Math.max(Math.min(f12 + f, 1.0f), 0.0f);
                    if (fMax != touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.IEngagementSignalsCallbackStubProxy) {
                        touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1.setProgress(fMax);
                        motionTracker2.ColorUtils();
                        touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1._CREATION = touchResponse5.CoroutineDebuggingKt != 0.0f ? motionTracker2.IsEnabledMessage() / touchResponse5.ColorUtils[0] : motionTracker2.ColorUtilsCompanion() / touchResponse5.ColorUtils[1];
                    } else {
                        touchResponse5.WakelockPlusApiCompanionExternalSyntheticLambda1._CREATION = 0.0f;
                    }
                    touchResponse5.ToggleMessage = motionEvent.getRawX();
                    touchResponse5.ToggleMessageCompanion = motionEvent.getRawY();
                }
            }
        }
        this.ColorUtilsCompanion = motionEvent.getRawX();
        this.ColorUtils = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (motionTracker = this._BOUNDARY) == null) {
            return;
        }
        motionTracker.FlutterError();
        this._BOUNDARY = null;
        if (motionLayout.ColorUtilsCompanion != -1) {
            IsEnabledMessageCompanion(motionLayout, motionLayout.ColorUtilsCompanion);
        }
    }

    public final Interpolator IsEnabledMessage() {
        int i = this.IsEnabledMessageCompanion.WakelockPlusApi;
        if (i == -2) {
            return AnimationUtils.loadInterpolator(this._CREATION.getContext(), this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2);
        }
        if (i == -1) {
            return new Interpolator() { // from class: androidx.constraintlayout.motion.widget.MotionScene.1
                final /* synthetic */ Easing ColorUtilsCompanion;

                AnonymousClass1(Easing easing) {
                    easing = easing;
                }

                @Override // android.animation.TimeInterpolator
                public float getInterpolation(float f) {
                    return (float) easing.ColorUtilsCompanion(f);
                }
            };
        }
        if (i == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i == 1) {
            return new AccelerateInterpolator();
        }
        if (i == 2) {
            return new DecelerateInterpolator();
        }
        if (i == 4) {
            return new AnticipateInterpolator();
        }
        if (i != 5) {
            return null;
        }
        return new BounceInterpolator();
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionScene$1 */
    class AnonymousClass1 implements Interpolator {
        final /* synthetic */ Easing ColorUtilsCompanion;

        AnonymousClass1(Easing easing) {
            easing = easing;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) easing.ColorUtilsCompanion(f);
        }
    }

    final void IsEnabledMessage(MotionLayout motionLayout) {
        for (int i = 0; i < this.WakelockPlusApiCompanionExternalSyntheticLambda1.size(); i++) {
            int iKeyAt = this.WakelockPlusApiCompanionExternalSyntheticLambda1.keyAt(i);
            if (IsEnabledMessage(iKeyAt)) {
                return;
            }
            FlutterError(iKeyAt);
        }
        for (int i2 = 0; i2 < this.WakelockPlusApiCompanionExternalSyntheticLambda1.size(); i2++) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.valueAt(i2).FlutterError(motionLayout);
        }
    }

    private boolean IsEnabledMessage(int i) {
        int i2 = this.WakelockPlusApiCodec.get(i);
        int size = this.WakelockPlusApiCodec.size();
        while (i2 > 0) {
            if (i2 == i || size < 0) {
                return true;
            }
            i2 = this.WakelockPlusApiCodec.get(i2);
            size--;
        }
        return false;
    }

    private void FlutterError(int i) {
        int i2 = this.WakelockPlusApiCodec.get(i);
        if (i2 > 0) {
            FlutterError(this.WakelockPlusApiCodec.get(i));
            ConstraintSet constraintSet = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(i);
            ConstraintSet constraintSet2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(i2);
            if (constraintSet2 == null) {
                Debug.ColorUtils(this._CREATION.getContext(), i2);
                return;
            }
            for (Integer num : constraintSet2.IsEnabledMessage.keySet()) {
                int iIntValue = num.intValue();
                ConstraintSet.Constraint constraint = constraintSet2.IsEnabledMessage.get(num);
                if (!constraintSet.IsEnabledMessage.containsKey(Integer.valueOf(iIntValue))) {
                    constraintSet.IsEnabledMessage.put(Integer.valueOf(iIntValue), new ConstraintSet.Constraint());
                }
                ConstraintSet.Constraint constraint2 = constraintSet.IsEnabledMessage.get(Integer.valueOf(iIntValue));
                if (!constraint2.IsEnabledMessage.IEngagementSignalsCallbackStub) {
                    constraint2.IsEnabledMessage.ColorUtils(constraint.IsEnabledMessage);
                }
                if (!constraint2.FlutterError.IsEnabledMessage) {
                    constraint2.FlutterError.IsEnabledMessage(constraint.FlutterError);
                }
                if (!constraint2.WakelockPlusApi.ColorUtils) {
                    constraint2.WakelockPlusApi.IsEnabledMessageCompanion(constraint.WakelockPlusApi);
                }
                if (!constraint2.ColorUtils.ColorUtilsCompanion) {
                    constraint2.ColorUtils.IsEnabledMessageCompanion(constraint.ColorUtils);
                }
                for (String str : constraint.IsEnabledMessageCompanion.keySet()) {
                    if (!constraint2.IsEnabledMessageCompanion.containsKey(str)) {
                        constraint2.IsEnabledMessageCompanion.put(str, constraint.IsEnabledMessageCompanion.get(str));
                    }
                }
            }
            this.WakelockPlusApiCodec.put(i, -1);
        }
    }

    final boolean IsEnabledMessageCompanion(MotionLayout motionLayout, int i) {
        if (this._BOUNDARY != null || this.ArtificialStackFrames) {
            return false;
        }
        for (Transition transition : this.Messages_gKt) {
            if (transition.IsEnabledMessageCompanion != 0 && this.IsEnabledMessageCompanion != transition) {
                if (i == transition.IsEnabledMessage && (transition.IsEnabledMessageCompanion == 4 || transition.IsEnabledMessageCompanion == 2)) {
                    motionLayout.IsEnabledMessage(MotionLayout.TransitionState.FINISHED);
                    motionLayout.ColorUtils(transition);
                    if (transition.IsEnabledMessageCompanion != 4) {
                        motionLayout.setProgress(1.0f);
                        motionLayout.FlutterError(true);
                        motionLayout.IsEnabledMessage(MotionLayout.TransitionState.SETUP);
                        motionLayout.IsEnabledMessage(MotionLayout.TransitionState.MOVING);
                        motionLayout.IsEnabledMessage(MotionLayout.TransitionState.FINISHED);
                        motionLayout.FlutterError();
                    } else {
                        motionLayout.ColorUtilsCompanion(1.0f);
                        motionLayout.IsEnabledMessage(MotionLayout.TransitionState.SETUP);
                        motionLayout.IsEnabledMessage(MotionLayout.TransitionState.MOVING);
                    }
                    return true;
                }
                if (i == transition.ColorUtils && (transition.IsEnabledMessageCompanion == 3 || transition.IsEnabledMessageCompanion == 1)) {
                    motionLayout.IsEnabledMessage(MotionLayout.TransitionState.FINISHED);
                    motionLayout.ColorUtils(transition);
                    if (transition.IsEnabledMessageCompanion != 3) {
                        motionLayout.setProgress(0.0f);
                        motionLayout.FlutterError(true);
                        motionLayout.IsEnabledMessage(MotionLayout.TransitionState.SETUP);
                        motionLayout.IsEnabledMessage(MotionLayout.TransitionState.MOVING);
                        motionLayout.IsEnabledMessage(MotionLayout.TransitionState.FINISHED);
                        motionLayout.FlutterError();
                    } else {
                        motionLayout.ColorUtilsCompanion(0.0f);
                        motionLayout.IsEnabledMessage(MotionLayout.TransitionState.SETUP);
                        motionLayout.IsEnabledMessage(MotionLayout.TransitionState.MOVING);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void IsEnabledMessageCompanion(int r7, int r8) {
        /*
            r6 = this;
            androidx.constraintlayout.widget.StateSet r0 = r6.ToggleMessageCompanion
            r1 = -1
            if (r0 == 0) goto L17
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r0 = r0.IsEnabledMessage(r7, r2, r2)
            if (r0 != r1) goto Le
            r0 = r7
        Le:
            androidx.constraintlayout.widget.StateSet r3 = r6.ToggleMessageCompanion
            int r2 = r3.IsEnabledMessage(r8, r2, r2)
            if (r2 == r1) goto L18
            goto L19
        L17:
            r0 = r7
        L18:
            r2 = r8
        L19:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.MotionScene$Transition> r3 = r6.Messages_gKt
            java.util.Iterator r3 = r3.iterator()
        L1f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L59
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.MotionScene$Transition r4 = (androidx.constraintlayout.motion.widget.MotionScene.Transition) r4
            int r5 = androidx.constraintlayout.motion.widget.MotionScene.Transition.FlutterError(r4)
            if (r5 != r2) goto L37
            int r5 = androidx.constraintlayout.motion.widget.MotionScene.Transition.ColorUtilsCompanion(r4)
            if (r5 == r0) goto L43
        L37:
            int r5 = androidx.constraintlayout.motion.widget.MotionScene.Transition.FlutterError(r4)
            if (r5 != r8) goto L1f
            int r5 = androidx.constraintlayout.motion.widget.MotionScene.Transition.ColorUtilsCompanion(r4)
            if (r5 != r7) goto L1f
        L43:
            r6.IsEnabledMessageCompanion = r4
            if (r4 == 0) goto L58
            androidx.constraintlayout.motion.widget.TouchResponse r7 = androidx.constraintlayout.motion.widget.MotionScene.Transition.WakelockPlusApiCompanionExternalSyntheticLambda0(r4)
            if (r7 == 0) goto L58
            androidx.constraintlayout.motion.widget.MotionScene$Transition r7 = r6.IsEnabledMessageCompanion
            androidx.constraintlayout.motion.widget.TouchResponse r7 = androidx.constraintlayout.motion.widget.MotionScene.Transition.WakelockPlusApiCompanionExternalSyntheticLambda0(r7)
            boolean r8 = r6.IsEnabledMessage
            r7.ColorUtilsCompanion(r8)
        L58:
            return
        L59:
            androidx.constraintlayout.motion.widget.MotionScene$Transition r7 = r6.WakelockPlusApiCompanionExternalSyntheticLambda0
            java.util.ArrayList<androidx.constraintlayout.motion.widget.MotionScene$Transition> r3 = r6.WakelockPlusApiCompanion
            java.util.Iterator r3 = r3.iterator()
        L61:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L75
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.MotionScene$Transition r4 = (androidx.constraintlayout.motion.widget.MotionScene.Transition) r4
            int r5 = androidx.constraintlayout.motion.widget.MotionScene.Transition.FlutterError(r4)
            if (r5 != r8) goto L61
            r7 = r4
            goto L61
        L75:
            androidx.constraintlayout.motion.widget.MotionScene$Transition r8 = new androidx.constraintlayout.motion.widget.MotionScene$Transition
            r8.<init>(r6, r7)
            androidx.constraintlayout.motion.widget.MotionScene.Transition.IsEnabledMessageCompanion(r8, r0)
            androidx.constraintlayout.motion.widget.MotionScene.Transition.IsEnabledMessage(r8, r2)
            if (r0 == r1) goto L87
            java.util.ArrayList<androidx.constraintlayout.motion.widget.MotionScene$Transition> r7 = r6.Messages_gKt
            r7.add(r8)
        L87:
            r6.IsEnabledMessageCompanion = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionScene.IsEnabledMessageCompanion(int, int):void");
    }
}
