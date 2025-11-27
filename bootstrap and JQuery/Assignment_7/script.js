$(document).ready(function() {
  $('.nav-link').on('click', function() {
    const tabName = $(this).text();
    console.log(tabName + " tab opened");
  });
});
