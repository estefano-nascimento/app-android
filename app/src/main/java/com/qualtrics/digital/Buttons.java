package com.qualtrics.digital;

/* JADX INFO: loaded from: classes10.dex */
class Buttons implements Cloneable {
    int BorderRadius;
    ButtonOptions ButtonOne;
    String ButtonStyle;
    ButtonOptions ButtonTwo;
    String CloseButtonBackgroundColor = "#00FFFFFF";
    String CloseButtonColor;
    String LinkAlignment;
    String LinkColor;
    int Number;

    Buttons() {
    }

    public boolean hasCloseButton() {
        String str = this.CloseButtonColor;
        return (str == null || str.equals("")) ? false : true;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Buttons m1238clone() {
        try {
            Buttons buttons = (Buttons) super.clone();
            buttons.ButtonOne = buttons.ButtonOne.m1237clone();
            buttons.ButtonTwo = buttons.ButtonTwo.m1237clone();
            return buttons;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
