const ApiError = require('./api-error');

function validateEmail(value) {
  if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(String(value).trim())) {
    throw new ApiError(400, 'Email không đúng định dạng.');
  }
}

module.exports = { validateEmail };
