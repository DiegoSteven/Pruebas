package com.origami.app.config;

import com.origami.app.AppProps;
import jodd.props.Props;

/**
 *
 * @author AngelNavarro
 */
public class SgmeeProps extends Props {

    /**
     *
     * @param key
     * @return
     */
    @Override
    public String getValue(String key) {
        String fullname = "sgmee." + key;
        String appProp = AppProps.getString(fullname);
        return appProp != null ? appProp : super.getValue(key);
    }

}
