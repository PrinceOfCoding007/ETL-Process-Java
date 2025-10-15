package com.etl.transform;

import com.etl.model.UserRecord;
import com.etl.util.LogUtil;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class DataTransformer {
    private static final Logger logger = LogUtil.getLogger(DataTransformer.class.getName());

    public List<UserRecord> transform(List<UserRecord> records) {
        logger.info("Filtering users with city information...");
        List<UserRecord> filtered = records.stream()
                .filter(u -> u.getAddress() != null && u.getAddress().getCity() != null)
                .collect(Collectors.toList());

        logger.info("Records after transformation: " + filtered.size());
        return filtered;
    }
}
