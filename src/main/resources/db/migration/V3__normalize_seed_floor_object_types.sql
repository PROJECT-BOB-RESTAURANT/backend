UPDATE floor_object
SET
    type = CASE
        WHEN UPPER(type) = 'TABLE' THEN
            CASE
                WHEN COALESCE(CAST(JSON_UNQUOTE(JSON_EXTRACT(metadata, '$.seats')) AS UNSIGNED), 0) >= 8
                    OR width >= 120
                    OR height >= 120
                    THEN 'large_table'
                WHEN ABS(width - height) <= 10 THEN 'round_table'
                ELSE 'square_table'
            END
        WHEN UPPER(type) IN ('CHAIR', 'DECOR') THEN 'custom_rectangle'
        ELSE LOWER(type)
    END,
    metadata = CASE
        WHEN UPPER(type) = 'TABLE' THEN
            JSON_SET(
                metadata,
                '$.seats', GREATEST(1, COALESCE(CAST(JSON_UNQUOTE(JSON_EXTRACT(metadata, '$.seats')) AS UNSIGNED), 4)),
                '$.label', COALESCE(
                    NULLIF(JSON_UNQUOTE(JSON_EXTRACT(metadata, '$.label')), ''),
                    CONCAT('T-', LPAD(COALESCE(CAST(JSON_UNQUOTE(JSON_EXTRACT(metadata, '$.no')) AS UNSIGNED), 1), 2, '0'))
                )
            )
        WHEN UPPER(type) = 'CHAIR' THEN
            JSON_SET(
                metadata,
                '$.label', COALESCE(NULLIF(JSON_UNQUOTE(JSON_EXTRACT(metadata, '$.label')), ''), 'Chair')
            )
        WHEN UPPER(type) = 'DECOR' THEN
            JSON_SET(
                metadata,
                '$.label', COALESCE(NULLIF(JSON_UNQUOTE(JSON_EXTRACT(metadata, '$.label')), ''), 'Decor')
            )
        ELSE metadata
    END
WHERE UPPER(type) IN ('TABLE', 'CHAIR', 'DECOR')
   OR type REGEXP '^[A-Z_]+$';
