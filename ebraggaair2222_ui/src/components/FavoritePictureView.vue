<template> 


    <div>
        <div class="row card-container">
            <div class="col favorite-card" v-for="favorite in favorites" :key="favorite.favoriteId">
                <div class="favorite-info">
                
                         <div class="favorite-image">
                            <img :src="require('@/assets/a01.png')" alt="Favorite image" class="favorite-img" />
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
        favorites: Array,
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

.favorite-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.favorite-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.favorite-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.favorite-info {
    margin-top: 0px;
}

.favorite-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.favorite-details p {
    margin-top: 0px;
    text-align: left;
}

.favorite-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.favorite-image {
	height: 200px;

}

.favorite-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
