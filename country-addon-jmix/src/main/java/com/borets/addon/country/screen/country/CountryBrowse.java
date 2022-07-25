package com.borets.addon.country.screen.country;

import com.borets.addon.country.entity.Country;
import io.jmix.ui.screen.*;

@UiController("country_Country.browse")
@UiDescriptor("country-browse.xml")
@LookupComponent("countriesTable")
public class CountryBrowse extends StandardLookup<Country> {

    @Install(to = "countriesTable", subject = "iconProvider")
    private String countriesTableIconProvider(Country country) {
        return country.getPicture();
    }

}