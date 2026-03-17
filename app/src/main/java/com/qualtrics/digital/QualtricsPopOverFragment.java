package com.qualtrics.digital;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.gson.Gson;
import com.qualtrics.digital.theming.fonts.FontTheme;
import com.qualtrics.digital.theming.prompt.MobileAppPromptTheme;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import o.ICustomTabsService;
import o.ToggleMessage;

/* JADX INFO: loaded from: classes10.dex */
public class QualtricsPopOverFragment extends Fragment {
    public static final String CLOSE_DIALOG = "Close Dialog";
    OnCreativeButtonPressedListener a;
    private static final byte[] $$c = {68, 82, 68, 45};
    private static final int $$d = 151;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {97, 113, 109, -41, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 181;
    private static int FlutterError = 0;
    private static int ColorUtilsCompanion = 1;
    private static long ColorUtils = -6624449839315513226L;

    public interface OnCreativeButtonPressedListener {
        void onCreativeButtonPressed(String str);
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                QualtricsPopOverFragment qualtricsPopOverFragment = QualtricsPopOverFragment.this;
                OnCreativeButtonPressedListener onCreativeButtonPressedListener = qualtricsPopOverFragment.a;
                if (onCreativeButtonPressedListener != null) {
                    onCreativeButtonPressedListener.onCreativeButtonPressed("negative");
                } else {
                    qualtricsPopOverFragment.getActivity().finish();
                }
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ ButtonOptions a;

        b(ButtonOptions buttonOptions) {
            this.a = buttonOptions;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                QualtricsPopOverFragment qualtricsPopOverFragment = QualtricsPopOverFragment.this;
                OnCreativeButtonPressedListener onCreativeButtonPressedListener = qualtricsPopOverFragment.a;
                if (onCreativeButtonPressedListener != null) {
                    onCreativeButtonPressedListener.onCreativeButtonPressed(this.a.Action);
                } else {
                    qualtricsPopOverFragment.getActivity().finish();
                }
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, int r7, short r8) {
        /*
            int r7 = r7 * 4
            int r0 = 1 - r7
            byte[] r1 = com.qualtrics.digital.QualtricsPopOverFragment.$$c
            int r8 = r8 * 4
            int r8 = 113 - r8
            int r6 = r6 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L17
            r8 = r6
            r4 = r7
            r3 = r2
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r6 = r6 + 1
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            r4 = r1[r6]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r5
        L2c:
            int r6 = r6 + r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsPopOverFragment.$$e(int, int, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(short r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r0 = 25 - r7
            int r6 = r6 * 3
            int r6 = 37 - r6
            byte[] r1 = com.qualtrics.digital.QualtricsPopOverFragment.$$a
            int r8 = r8 * 3
            int r8 = 73 - r8
            byte[] r0 = new byte[r0]
            int r7 = 24 - r7
            r2 = 0
            if (r1 != 0) goto L17
            r4 = r8
            r3 = r2
            r8 = r6
            goto L2c
        L17:
            r3 = r2
            r5 = r8
            r8 = r6
            r6 = r5
        L1b:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L28:
            r4 = r1[r8]
            int r3 = r3 + 1
        L2c:
            int r6 = r6 + r4
            int r8 = r8 + 1
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsPopOverFragment.c(short, int, byte, java.lang.Object[]):void");
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onAttach(activity);
        a(activity);
        int i4 = ColorUtilsCompanion + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                this.a = (OnCreativeButtonPressedListener) context;
                int i3 = 34 / 0;
            } else {
                this.a = (OnCreativeButtonPressedListener) context;
            }
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(context.toString());
            sb.append(" must implement OnCreativeButtonPressListener");
            throw new ClassCastException(sb.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        return getResources().getFont(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r4 == 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r4 == 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r4 = android.graphics.Typeface.DEFAULT;
        r1 = com.qualtrics.digital.QualtricsPopOverFragment.ColorUtilsCompanion + 105;
        com.qualtrics.digital.QualtricsPopOverFragment.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.graphics.Typeface b(int r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.qualtrics.digital.QualtricsPopOverFragment.FlutterError
            int r1 = r1 + 43
            int r2 = r1 % 128
            com.qualtrics.digital.QualtricsPopOverFragment.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L15
            r1 = 98
            int r1 = r1 / 0
            if (r4 != 0) goto L23
            goto L17
        L15:
            if (r4 != 0) goto L23
        L17:
            android.graphics.Typeface r4 = android.graphics.Typeface.DEFAULT
            int r1 = com.qualtrics.digital.QualtricsPopOverFragment.ColorUtilsCompanion
            int r1 = r1 + 105
            int r2 = r1 % 128
            com.qualtrics.digital.QualtricsPopOverFragment.FlutterError = r2
            int r1 = r1 % r0
            return r4
        L23:
            android.content.res.Resources r0 = r3.getResources()
            android.graphics.Typeface r4 = androidx.compose.ui.platform.RenderNodeApi29$$ExternalSyntheticApiModelOutline0.IsEnabledMessage(r0, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsPopOverFragment.b(int):android.graphics.Typeface");
    }

    public static QualtricsPopOverFragment newInstance(String str, int i, String str2) {
        int i2 = 2 % 2;
        QualtricsPopOverFragment qualtricsPopOverFragment = new QualtricsPopOverFragment();
        Bundle bundle = new Bundle();
        bundle.putString("CREATIVE_DEFINITION", str);
        bundle.putString("CREATIVE_THEME", str2);
        bundle.putInt("WIDTH", i);
        qualtricsPopOverFragment.setArguments(bundle);
        int i3 = FlutterError + 109;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return qualtricsPopOverFragment;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void d(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ToggleMessage toggleMessage = new ToggleMessage();
        toggleMessage.IsEnabledMessage = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        int i3 = $10 + 35;
        $11 = i3 % 128;
        int i4 = i3 % 2;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i5 = toggleMessage.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                Object objColorUtils = ICustomTabsService.ColorUtils(1141310207);
                if (objColorUtils == null) {
                    byte b2 = (byte) (-1);
                    byte b3 = (byte) (b2 + 1);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (56294 - TextUtils.indexOf((CharSequence) "", '0', 0)), 1528 - AndroidCharacter.getMirror('0'), KeyEvent.getDeadChar(0, 0) + 36, -1078681797, false, $$e(b2, b3, (byte) (b3 + 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i5] = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue() ^ (ColorUtils ^ (-6171705376137800136L));
                Object[] objArr3 = {toggleMessage, toggleMessage};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils2 == null) {
                    byte b4 = (byte) (-1);
                    byte b5 = (byte) (b4 + 1);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0') + 1), 704 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (ViewConfiguration.getScrollBarSize() >> 8) + 35, 15601263, false, $$e(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils2).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr2 = new char[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
            Object[] objArr4 = {toggleMessage, toggleMessage};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-77753429);
            if (objColorUtils3 == null) {
                byte b6 = (byte) (-1);
                byte b7 = (byte) (b6 + 1);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ExpandableListView.getPackedPositionGroup(0L), 703 - (ViewConfiguration.getFadingEdgeLength() >> 16), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35, 15601263, false, $$e(b6, b7, b7), new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            int i6 = $11 + 87;
            $10 = i6 % 128;
            int i7 = i6 % 2;
        }
        objArr[0] = new String(cArr2);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FontTheme headlineFont;
        View view;
        FontTheme fontTheme;
        FontTheme font;
        int i = 2 % 2;
        String string = getArguments().getString("CREATIVE_DEFINITION");
        String string2 = getArguments().getString("CREATIVE_THEME");
        if (string == null) {
            return null;
        }
        int i2 = getArguments().getInt("WIDTH");
        Gson gson = new Gson();
        PopOverCreative popOverCreative = (PopOverCreative) gson.fromJson(string, PopOverCreative.class);
        MobileAppPromptTheme mobileAppPromptTheme = (MobileAppPromptTheme) gson.fromJson(string2, MobileAppPromptTheme.class);
        RelativeLayout relativeLayoutA = a(popOverCreative);
        LinearLayout linearLayout = new LinearLayout(getActivity());
        linearLayout.setId(R.id.popOverBody);
        int iA = a(i2);
        a(16.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        shapeDrawable.getPaint().setColor(Color.parseColor(popOverCreative.CreativeDefinition.Options.Divider.Color));
        shapeDrawable.setIntrinsicHeight(a(popOverCreative.CreativeDefinition.Options.SizeAndStyle.getContentSpacing()));
        shapeDrawable.setIntrinsicWidth(iA);
        linearLayout.setDividerDrawable(shapeDrawable);
        a(linearLayout, iA, popOverCreative);
        relativeLayoutA.addView(linearLayout);
        a(linearLayout, popOverCreative);
        if (mobileAppPromptTheme != null) {
            int i3 = ColorUtilsCompanion + 53;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                mobileAppPromptTheme.getHeadlineFont();
                throw null;
            }
            headlineFont = mobileAppPromptTheme.getHeadlineFont();
        } else {
            headlineFont = null;
        }
        TextView textViewA = a(popOverCreative, headlineFont);
        a(linearLayout, textViewA, a(a(18.0f), textViewA, popOverCreative, mobileAppPromptTheme != null ? mobileAppPromptTheme.getDescriptionFont() : null));
        LinearLayout linearLayoutA = a(popOverCreative.CreativeDefinition.Options.Buttons.ButtonStyle.equals("full"), shapeDrawable.getIntrinsicHeight());
        LinearLayout linearLayout2 = new LinearLayout(getActivity());
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(getActivity());
        textView.setTextSize(2, 18.0f);
        textView.setText(popOverCreative.CreativeDefinition.Options.Buttons.ButtonOne.Text);
        boolean zA = a(iA, textView, popOverCreative);
        if (zA) {
            int i4 = ColorUtilsCompanion + 3;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            linearLayoutA.setOrientation(1);
        }
        linearLayout2.addView(linearLayoutA);
        Buttons buttons = popOverCreative.CreativeDefinition.Options.Buttons;
        View viewA = a(textView, buttons, buttons.ButtonOne, zA, true, linearLayoutA, mobileAppPromptTheme != null ? mobileAppPromptTheme.getButtonOneTheme().getFont() : null);
        StringBuilder sb = new StringBuilder();
        sb.append(popOverCreative.CreativeDefinition.Options.Buttons.ButtonOne.Text);
        sb.append(" button");
        viewA.setContentDescription(sb.toString());
        viewA.setId(R.id.popOverButtonOne);
        if (popOverCreative.CreativeDefinition.Options.Buttons.Number == 2) {
            TextView textView2 = new TextView(getActivity());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(popOverCreative.CreativeDefinition.Options.Buttons.ButtonTwo.Text);
            sb2.append(" button");
            textView2.setContentDescription(sb2.toString());
            textView2.setId(R.id.popOverButtonTwo);
            textView2.setText(popOverCreative.CreativeDefinition.Options.Buttons.ButtonTwo.Text);
            Buttons buttons2 = popOverCreative.CreativeDefinition.Options.Buttons;
            ButtonOptions buttonOptions = buttons2.ButtonTwo;
            if (mobileAppPromptTheme != null) {
                int i6 = ColorUtilsCompanion + 17;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    font = mobileAppPromptTheme.getButtonTwoTheme().getFont();
                    int i7 = 93 / 0;
                } else {
                    font = mobileAppPromptTheme.getButtonTwoTheme().getFont();
                }
                fontTheme = font;
            } else {
                int i8 = FlutterError + 5;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                fontTheme = null;
            }
            view = viewA;
            View viewA2 = a(textView2, buttons2, buttonOptions, zA, false, linearLayoutA, fontTheme);
            if (!zA) {
                linearLayoutA.addView(view);
                linearLayoutA.addView(viewA2);
                linearLayout.addView(linearLayout2);
                return relativeLayoutA;
            }
            linearLayoutA.addView(viewA2);
        } else {
            view = viewA;
        }
        linearLayoutA.addView(view);
        linearLayout.addView(linearLayout2);
        return relativeLayoutA;
    }

    @Override // android.app.Fragment
    public void onAttach(Context context) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            super.onAttach(context);
            a(context);
            int i3 = 89 / 0;
        } else {
            super.onAttach(context);
            a(context);
        }
    }

    @Override // android.app.Fragment
    public void onResume() throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
            int gidForName = Process.getGidForName("") + 873;
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 36;
            byte[] bArr = $$a;
            byte b2 = (byte) (-bArr[34]);
            byte b3 = bArr[15];
            Object[] objArr2 = new Object[1];
            c(b2, b3, b3, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, gidForName, iIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        Object obj = null;
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        d((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 18300, new char[]{34351, 49501, 2256, 20555, 39893, 58198, 10948, 29195, 48585, 1368, 19586, 37954, 57323, 10084, 28396, 46712, 61939, 14656, 33000, 51302, 5097, 23396}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        d(Color.rgb(0, 0, 0) + 16801607, new char[]{34347, 55653, 14497, 39915, 64289, 23112, 48512, 7405, 31763, 57168, 16100, 40503, 61811, 20664, 46025}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cRed = (char) Color.red(0);
            int packedPositionChild = 871 - ExpandableListView.getPackedPositionChild(0L);
            int i2 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 34;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            c(bArr2[22], (byte) (-bArr2[23]), (byte) (-bArr2[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cRed, packedPositionChild, i2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = ColorUtilsCompanion + 47;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char gidForName2 = (char) ((-1) - Process.getGidForName(""));
                int iRgb = Color.rgb(0, 0, 0) + 16778088;
                int iArgb = 35 - Color.argb(0, 0, 0, 0);
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                c(bArr3[15], bArr3[24], bArr3[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(gidForName2, iRgb, iArgb, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i7 = ~iIdentityHashCode;
            int i8 = ~(606456785 | i7);
            int i9 = ((((-1003706860) + ((10097698 | i8) * (-712))) + (((~(iIdentityHashCode | 616554483)) | (~(i7 | (-10097699)))) * (-712))) + (((-549133748) | i8) * 712)) - 1759987329;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            d(ExpandableListView.getPackedPositionChild(0L) + 34632, new char[]{34340, 360, 34998, 5114, 39804, 8769, 44421, 13521, 48145, 18207, 52955, 22074, 53609, 22689, 58313, 27402}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            d(30132 - Process.getGidForName(""), new char[]{34343, 62367, 27969, 59199, 20718, 51886, 17412, 45508, 11182, 42354, 7983, 35041, 625, 31760, 59852, 25520}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1726431377};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1187, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 32, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1759987329, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c2 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                    int windowTouchSlop = 872 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    int i12 = 36 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    c(bArr4[15], bArr4[24], bArr4[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c2, windowTouchSlop, i12, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getOffsetAfter("", 0), 1089 - TextUtils.indexOf((CharSequence) "", '0'), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    int i13 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 871;
                    int i14 = 35 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    c(bArr5[15], bArr5[24], bArr5[8], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), i13, i14, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    d(18301 - Gravity.getAbsoluteGravity(0, 0), new char[]{34351, 49501, 2256, 20555, 39893, 58198, 10948, 29195, 48585, 1368, 19586, 37954, 57323, 10084, 28396, 46712, 61939, 14656, 33000, 51302, 5097, 23396}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    d(24390 - ((byte) KeyEvent.getModifierMetaStateMask()), new char[]{34347, 55653, 14497, 39915, 64289, 23112, 48512, 7405, 31763, 57168, 16100, 40503, 61811, 20664, 46025}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cGreen = (char) Color.green(0);
                        int capsMode = TextUtils.getCapsMode("", 0, 0) + 872;
                        int maximumDrawingCacheSize = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        c(bArr6[22], (byte) (-bArr6[23]), (byte) (-bArr6[18]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cGreen, capsMode, maximumDrawingCacheSize, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0, 0);
                        int iAlpha = Color.alpha(0) + 35;
                        byte[] bArr7 = $$a;
                        byte b4 = (byte) (-bArr7[34]);
                        byte b5 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        c(b4, b5, b5, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(maximumFlingVelocity, iLastIndexOf, iAlpha, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i15 = ((int[]) objArr[3])[0];
        int i16 = ((int[]) objArr[2])[0];
        if (i16 != i15) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i17 = ColorUtilsCompanion + 67;
                FlutterError = i17 % 128;
                int i18 = i17 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i16));
        }
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i19 = ((int[]) objArr[0])[0];
        int i20 = ((int[]) objArr[2])[0];
        int i21 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i22 = ~new Random().nextInt();
        int i23 = i19 + (-922963107) + (((~((-418109865) | i22)) | (-737480669)) * (-983)) + (((~(i22 | (-737480669))) | 588514900) * 983);
        int i24 = (i23 << 13) ^ i23;
        int i25 = i24 ^ (i24 >>> 17);
        ((int[]) objArr18[0])[0] = i25 ^ (i25 << 5);
        int i26 = ColorUtilsCompanion + 37;
        FlutterError = i26 % 128;
        int i27 = i26 % 2;
        super.onResume();
        ActionBar supportActionBar = ((AppCompatActivity) getActivity()).getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessageCompanion();
        }
        int i28 = ColorUtilsCompanion + 1;
        FlutterError = i28 % 128;
        if (i28 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private void a(LinearLayout linearLayout, PopOverCreative popOverCreative) {
        int i = 2 % 2;
        if (!a(popOverCreative.CreativeDefinition.Options.Buttons)) {
            int i2 = ColorUtilsCompanion + 33;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            linearLayout.setShowDividers(3);
            int i4 = FlutterError + 107;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        linearLayout.setShowDividers(2);
        LinearLayout linearLayout2 = new LinearLayout(getActivity());
        linearLayout2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = a(20.0f);
        layoutParams.rightMargin = a(20.0f);
        linearLayout2.setLayoutParams(layoutParams);
        View view = new View(getActivity());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 0);
        layoutParams2.weight = 1.0f;
        view.setLayoutParams(layoutParams2);
        linearLayout2.addView(view);
        Buttons buttons = popOverCreative.CreativeDefinition.Options.Buttons;
        String str = buttons.CloseButtonColor;
        String str2 = buttons.CloseButtonBackgroundColor;
        ImageView imageView = new ImageView(getActivity());
        imageView.setContentDescription(CLOSE_DIALOG);
        imageView.setId(R.id.dialogCloseButton);
        imageView.setImageResource(R.drawable.ic_close_black_24dp);
        imageView.setColorFilter(Color.parseColor(str));
        imageView.setBackgroundColor(Color.parseColor(str2));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        imageView.setLayoutParams(layoutParams3);
        imageView.setOnClickListener(new a());
        linearLayout2.addView(imageView);
        linearLayout.addView(linearLayout2);
    }

    private boolean a(Buttons buttons) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean zHasCloseButton = buttons.hasCloseButton();
        int i4 = FlutterError + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zHasCloseButton;
    }

    private RelativeLayout a(PopOverCreative popOverCreative) {
        int i = 2 % 2;
        RelativeLayout relativeLayout = new RelativeLayout(getActivity());
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        relativeLayout.setBackgroundColor(popOverCreative.CreativeDefinition.Options.SizeAndStyle.getShadowBoxColor());
        relativeLayout.setClipToOutline(true);
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return relativeLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v9 int, still in use, count: 2, list:
          (r1v9 int) from 0x001a: ARITH (r1v9 int) >> (wrap:int:0x0016: INVOKE (r4v0 'this' com.qualtrics.digital.QualtricsPopOverFragment A[IMMUTABLE_TYPE, THIS]), (40.0f float) VIRTUAL call: com.qualtrics.digital.QualtricsPopOverFragment.a(float):int A[MD:(float):int (m), WRAPPED] (LINE:257)) A[WRAPPED] (LINE:257)
          (r1v9 int) from 0x003e: PHI (r1v8 int) = (r1v4 int), (r1v9 int) binds: [B:8:0x0029, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    private int a(int r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.qualtrics.digital.QualtricsPopOverFragment.FlutterError
            int r1 = r1 + 65
            int r2 = r1 % 128
            com.qualtrics.digital.QualtricsPopOverFragment.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 1132593152(0x43820000, float:260.0)
            r3 = 1109393408(0x42200000, float:40.0)
            if (r1 != 0) goto L1f
            int r1 = r4.a(r2)
            int r2 = r4.a(r3)
            int r2 = r1 >> r2
            if (r5 >= r2) goto L3e
            goto L2b
        L1f:
            int r1 = r4.a(r2)
            int r2 = r4.a(r3)
            int r2 = r1 - r2
            if (r5 >= r2) goto L3e
        L2b:
            int r1 = com.qualtrics.digital.QualtricsPopOverFragment.FlutterError
            int r1 = r1 + 33
            int r2 = r1 % 128
            com.qualtrics.digital.QualtricsPopOverFragment.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            int r0 = r4.a(r3)
            if (r1 != 0) goto L3c
            int r5 = r5 % r0
            goto L3d
        L3c:
            int r5 = r5 - r0
        L3d:
            return r5
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsPopOverFragment.a(int):int");
    }

    int a(float f) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return AbstractC0378g.a(f, getResources());
        }
        AbstractC0378g.a(f, getResources());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void a(LinearLayout linearLayout, int i, PopOverCreative popOverCreative) {
        int i2 = 2 % 2;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, -2);
        layoutParams.addRule(13);
        layoutParams.topMargin = a(40.0f);
        layoutParams.bottomMargin = a(40.0f);
        linearLayout.setPadding(0, a(16.0f), 0, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(1);
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor(popOverCreative.CreativeDefinition.Options.SizeAndStyle.InterceptColor));
        gradientDrawable.setCornerRadius(a(popOverCreative.CreativeDefinition.Options.SizeAndStyle.BorderRadius));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setElevation(popOverCreative.CreativeDefinition.Options.SizeAndStyle.getDropShadow());
        int i3 = ColorUtilsCompanion + 125;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void a(LinearLayout linearLayout, TextView textView, TextView textView2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (!textView.getText().equals("")) {
            linearLayout.addView(textView);
            int i4 = ColorUtilsCompanion + 19;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 2;
            }
        }
        if (!(!textView2.getText().equals(""))) {
            return;
        }
        int i6 = FlutterError + 11;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        linearLayout.addView(textView2);
        if (i7 == 0) {
            throw null;
        }
    }

    private TextView a(PopOverCreative popOverCreative, FontTheme fontTheme) {
        int i = 2 % 2;
        TextView textView = new TextView(getActivity());
        textView.setContentDescription(popOverCreative.CreativeDefinition.Options.Title.Text);
        textView.setId(R.id.popOverTitle);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = a(20.0f);
        layoutParams.rightMargin = a(20.0f);
        layoutParams.gravity = 17;
        textView.setLayoutParams(layoutParams);
        textView.setText(popOverCreative.CreativeDefinition.Options.Title.Text);
        textView.setTextColor(Color.parseColor(popOverCreative.CreativeDefinition.Options.Title.Color));
        if (Build.VERSION.SDK_INT < 26 || fontTheme == null) {
            textView.setTextSize(2, popOverCreative.CreativeDefinition.Options.Title.getTextSize());
            if (popOverCreative.CreativeDefinition.Options.Title.Bold) {
                textView.setTypeface(textView.getTypeface(), 1);
            }
        } else {
            int i2 = ColorUtilsCompanion + 95;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            textView.setTypeface(b(fontTheme.getFontRes()));
            textView.setTextSize(2, fontTheme.getSize());
            textView.setTypeface(textView.getTypeface(), 1);
            int i4 = ColorUtilsCompanion + 35;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        textView.setTextAlignment(popOverCreative.CreativeDefinition.Options.Title.getAlignment());
        return textView;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.widget.TextView a(int r7, android.widget.TextView r8, com.qualtrics.digital.PopOverCreative r9, com.qualtrics.digital.theming.fonts.FontTheme r10) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            android.widget.TextView r1 = new android.widget.TextView
            android.app.Activity r2 = r6.getActivity()
            r1.<init>(r2)
            com.qualtrics.digital.PopOverCreativeDefinition r2 = r9.CreativeDefinition
            com.qualtrics.digital.PopOverOptions r2 = r2.Options
            com.qualtrics.digital.DescriptionTextOptions r2 = r2.Description
            java.lang.String r2 = r2.Text
            r1.setContentDescription(r2)
            int r2 = com.qualtrics.digital.R.id.popOverDescription
            r1.setId(r2)
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r3 = -1
            r4 = -2
            r2.<init>(r3, r4)
            r3 = 17
            r2.gravity = r3
            r4 = 1101004800(0x41a00000, float:20.0)
            int r5 = r6.a(r4)
            r2.leftMargin = r5
            int r4 = r6.a(r4)
            r2.rightMargin = r4
            int r7 = r7 / r0
            r2.topMargin = r7
            r2.bottomMargin = r7
            r1.setLayoutParams(r2)
            com.qualtrics.digital.PopOverCreativeDefinition r7 = r9.CreativeDefinition
            com.qualtrics.digital.PopOverOptions r7 = r7.Options
            com.qualtrics.digital.DescriptionTextOptions r7 = r7.Description
            java.lang.String r7 = r7.Text
            r1.setText(r7)
            com.qualtrics.digital.PopOverCreativeDefinition r7 = r9.CreativeDefinition
            com.qualtrics.digital.PopOverOptions r7 = r7.Options
            com.qualtrics.digital.DescriptionTextOptions r7 = r7.Description
            java.lang.String r7 = r7.Color
            int r7 = android.graphics.Color.parseColor(r7)
            r1.setTextColor(r7)
            int r7 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r7 < r2) goto L84
            int r7 = com.qualtrics.digital.QualtricsPopOverFragment.FlutterError
            int r7 = r7 + 97
            int r2 = r7 % 128
            com.qualtrics.digital.QualtricsPopOverFragment.ColorUtilsCompanion = r2
            int r7 = r7 % r0
            if (r10 == 0) goto L84
            int r7 = r10.getFontRes()
            android.graphics.Typeface r7 = r6.b(r7)
            r1.setTypeface(r7)
            int r7 = r10.getSize()
            float r7 = (float) r7
            r1.setTextSize(r0, r7)
            int r7 = com.qualtrics.digital.QualtricsPopOverFragment.FlutterError
            int r7 = r7 + r3
            int r8 = r7 % 128
            com.qualtrics.digital.QualtricsPopOverFragment.ColorUtilsCompanion = r8
        L82:
            int r7 = r7 % r0
            goto Lb6
        L84:
            com.qualtrics.digital.PopOverCreativeDefinition r7 = r9.CreativeDefinition
            com.qualtrics.digital.PopOverOptions r7 = r7.Options
            com.qualtrics.digital.DescriptionTextOptions r7 = r7.Description
            int r7 = r7.getTextSize()
            float r7 = (float) r7
            r1.setTextSize(r0, r7)
            com.qualtrics.digital.PopOverCreativeDefinition r7 = r9.CreativeDefinition
            com.qualtrics.digital.PopOverOptions r7 = r7.Options
            com.qualtrics.digital.DescriptionTextOptions r7 = r7.Description
            boolean r7 = r7.Bold
            if (r7 == 0) goto Lb6
            int r7 = com.qualtrics.digital.QualtricsPopOverFragment.ColorUtilsCompanion
            int r7 = r7 + 113
            int r10 = r7 % 128
            com.qualtrics.digital.QualtricsPopOverFragment.FlutterError = r10
            int r7 = r7 % r0
            android.graphics.Typeface r7 = r8.getTypeface()
            r8 = 1
            r1.setTypeface(r7, r8)
            int r7 = com.qualtrics.digital.QualtricsPopOverFragment.ColorUtilsCompanion
            int r7 = r7 + 87
            int r8 = r7 % 128
            com.qualtrics.digital.QualtricsPopOverFragment.FlutterError = r8
            goto L82
        Lb6:
            com.qualtrics.digital.PopOverCreativeDefinition r7 = r9.CreativeDefinition
            com.qualtrics.digital.PopOverOptions r7 = r7.Options
            com.qualtrics.digital.DescriptionTextOptions r7 = r7.Description
            int r7 = r7.getAlignment()
            r1.setTextAlignment(r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsPopOverFragment.a(int, android.widget.TextView, com.qualtrics.digital.PopOverCreative, com.qualtrics.digital.theming.fonts.FontTheme):android.widget.TextView");
    }

    private LinearLayout a(boolean z, int i) {
        int i2 = 2 % 2;
        LinearLayout linearLayout = new LinearLayout(getActivity());
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iA = a(25.0f);
        layoutParams.topMargin = (iA / 2) + i;
        if (!z) {
            int i3 = ColorUtilsCompanion + 61;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            layoutParams.bottomMargin = iA;
            int i5 = FlutterError + 91;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(17);
        return linearLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(int r8, android.widget.TextView r9, com.qualtrics.digital.PopOverCreative r10) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsPopOverFragment.a(int, android.widget.TextView, com.qualtrics.digital.PopOverCreative):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.widget.TextView a(android.widget.TextView r23, com.qualtrics.digital.Buttons r24, com.qualtrics.digital.ButtonOptions r25, boolean r26, boolean r27, android.widget.LinearLayout r28, com.qualtrics.digital.theming.fonts.FontTheme r29) {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsPopOverFragment.a(android.widget.TextView, com.qualtrics.digital.Buttons, com.qualtrics.digital.ButtonOptions, boolean, boolean, android.widget.LinearLayout, com.qualtrics.digital.theming.fonts.FontTheme):android.widget.TextView");
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        if (i3 == 0) {
            throw null;
        }
    }
}
