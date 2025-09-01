<template> 


    <div>
        <div class="row card-container">
            <div class="col listingAmenity-card" v-for="listingAmenity in listingAmenitys" :key="listingAmenity.listingAmenityId">
                <div class="listingAmenity-info">
                
                         <div class="listingAmenity-image">
                            <img :src="require('@/assets/a01.png')" alt="ListingAmenity image" class="listingAmenity-img" />
                        </div>

  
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
        listingAmenitys: Array,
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

.listingAmenity-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.listingAmenity-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.listingAmenity-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.listingAmenity-info {
    margin-top: 0px;
}

.listingAmenity-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.listingAmenity-details p {
    margin-top: 0px;
    text-align: left;
}

.listingAmenity-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.listingAmenity-image {
	height: 200px;

}

.listingAmenity-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
