var exec = require('cordova/exec');

exports.saveImage = function (base64, fileName, success, error) {
  exec(success, error, 'MediaStoreWriter', 'saveImage', [base64, fileName]);
};
