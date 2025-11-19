package com.origami.common.util;

/**
 * @author AngelNavarro
 */
public class PhoneUtils {

    /**
     *
     * @param number
     * @param reg
     * @return
     */
    public static boolean getValidNumber(String number, String reg) {
        boolean flag = false;
//        PhoneNumberUtil pnu;
//        Phonenumber.PhoneNumber nProto;
//        try {
//            pnu = com.google.i18n.phonenumbers.PhoneNumberUtil.getInstance();
//            nProto = pnu.parse(number, reg);
//            if (nProto != null) {
//                flag = pnu.isPossibleNumber(nProto) == true && pnu.isValidNumber(nProto) == true;
//            } else {
//                flag = false;
//            }
//        } catch (Exception e) {
//            flag = false;
//            Logger.getLogger(PhoneUtils.class.getName()).log(Level.SEVERE, null, e);
//        }
        return flag;
    }

}
