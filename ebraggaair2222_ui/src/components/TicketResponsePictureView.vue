<template> 


    <div>
        <div class="row card-container">
            <div class="col ticketResponse-card" v-for="ticketResponse in ticketResponses" :key="ticketResponse.ticketResponseId">
                <div class="ticketResponse-info">
                
                         <div class="ticketResponse-image">
                            <img :src="require('@/assets/a01.png')" alt="TicketResponse image" class="ticketResponse-img" />
                        </div>

        		<div class="ticketResponse-name"><a :href="'#ticketResponse/' +  ticketResponse.ticketResponseId"  target="_blank" class="ticketResponse-link">{{ ticketResponse.responseContent }}</a></div>
		  	        		<div class="ticketResponse-detail">{{ ticketResponse.responseDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        ticketResponses: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.ticketResponse-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.ticketResponse-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.ticketResponse-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.ticketResponse-info {
    margin-top: 0px;
}

.ticketResponse-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.ticketResponse-details p {
    margin-top: 0px;
    text-align: left;
}

.ticketResponse-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.ticketResponse-image {
	height: 200px;

}

.ticketResponse-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
