-- Run on ALTBANK (read-only). Export the result as CSV and send it back.
-- Closes SaveCurrencyRateCommand and SaveBalanceHistoryCommand.
SELECT owner, package_name, object_name, overload, position,
       argument_name, data_type, in_out, defaulted
FROM   all_arguments
WHERE  object_name IN ('CBL_FN_SAVE_RATE', 'CBL_FN_SAVE_HISTORY', 'PRC_GENERATE_BALCERBER')
ORDER  BY owner, package_name, object_name, overload, position;
