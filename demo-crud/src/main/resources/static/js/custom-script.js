$(document).ready(function() {
    
    // --- Delete Confirmation using SweetAlert ---
    // 'delete-link' అనే క్లాస్ ఉన్న లింక్‌పై క్లిక్ చేసినప్పుడు...
    $('.delete-link').on('click', function(event) {
        event.preventDefault(); // లింక్‌ను వెంటనే ఫాలో అవ్వకుండా ఆపు
        
        var deleteUrl = $(this).attr('href'); // లింక్ యొక్క URLను తీసుకో
        
        Swal.fire({
            title: 'Are you sure?',
            text: "You won't be able to revert this!",
            icon: 'warning',
            showCancelButton: true,
            confirmButtonColor: '#3085d6',
            cancelButtonColor: '#d33',
            confirmButtonText: 'Yes, delete it!'
        }).then((result) => {
            if (result.isConfirmed) {
                // యూజర్ 'Yes' అని క్లిక్ చేస్తే, ఆ URLకి వెళ్ళు
                window.location.href = deleteUrl;
            }
        });
    });
	$(document).ready(function() {
	    
	    // --- Delete Confirmation using SweetAlert ---
	    $('.delete-link').on('click', function(event) {
	        event.preventDefault(); 
	        var deleteUrl = $(this).attr('href'); 
	        
	        Swal.fire({
	            title: 'Are you sure?',
	            text: "You won't be able to revert this!",
	            icon: 'warning',
	            showCancelButton: true,
	            confirmButtonColor: '#3085d6',
	            cancelButtonColor: '#d33',
	            confirmButtonText: 'Yes, delete it!'
	        }).then((result) => {
	            if (result.isConfirmed) {
	                window.location.href = deleteUrl;
	            }
	        });
	    });

	    // --- Form Validation using jQuery Validation Plugin ---
	    if ($('#userForm').length) { // Check if the form exists on the page
	        $('#userForm').validate({
	            rules: {
	                name: {
	                    required: true,
	                    minlength: 3
	                },
	                email: {
	                    required: true,
	                    email: true // ఇది సరైన ఈమెయిల్ ఫార్మాట్‌ను చెక్ చేస్తుంది
	                }
	            },
	            messages: {
	                name: {
	                    required: "Please enter your full name.",
	                    minlength: "Name must be at least 3 characters long."
	                },
	                email: {
	                    required: "Please enter your email address.",
	                    email: "Please enter a valid email address."
	                }
	            },
	            errorElement: 'div',
	            errorClass: 'text-danger', // Bootstrap 5 error color
	            errorPlacement: function(error, element) {
	                error.insertAfter(element);
	            }
	        });
	    }
	});
});