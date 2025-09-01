
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Cancellation Policys</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalCancellationPolicys = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalCancellationPolicys">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add CancellationPolicy</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="CancellationPolicyId" type="text" placeholder="Enter CancellationPolicyId" v-model="cancellationPolicyToAdd.cancellationPolicyId"></base-input>
  <base-input label="PolicyDetails" type="text" placeholder="Enter PolicyDetails" v-model="cancellationPolicyToAdd.policyDetails"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">CancellationPolicys</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="cancellationPolicys" :row-key="record => record.CancellationPolicyId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="cancellationPolicyId" slot-scope="dataIndex">
	              	<router-link  :to="`/cancellationPolicy/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <CancellationPolicyPictureView :cancellationPolicys="cancellationPolicys" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import CancellationPolicyService from "../services/CancellationPolicyService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import CancellationPolicyPictureView from './CancellationPolicyPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const cancellationPolicysColumns = [
  "cancellationPolicyId",
  "cancellationPolicyId"
]

export default {
  props: {
    cancellationPolicys: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    CancellationPolicyPictureView
  },

  data() {
    return {
      modalCancellationPolicys: false,
        isTableView: false,

      columns: [
        {
          title: 'Cancellation Policy Id',
		dataIndex: 'cancellationPolicyId',
          visible: true,
          scopedSlots: { customRender: 'cancellationPolicyId' },
          sorter: true
          //sorter: (a, b) => a.cancellationPolicyId - b.cancellationPolicyId,
          //sorter: (a, b) => a.cancellationPolicyId.localeCompare(b.cancellationPolicyId),
        },
        {
          title: 'Policy Details',
		dataIndex: 'policyDetails',
          visible: true,
          scopedSlots: { customRender: 'policyDetails' },
          sorter: true
          //sorter: (a, b) => a.policyDetails - b.policyDetails,
          //sorter: (a, b) => a.policyDetails.localeCompare(b.policyDetails),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} cancellationPolicys`,
			},

			cancellationPolicys: [],
			cancellationPolicyToAdd: {},

			cancellationPolicysTable: {
				columns: [...cancellationPolicysColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'cancellationPolicyId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForCancellationPolicysChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderCancellationPolicysTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let cancellationPolicysTableData = [];
			for (let i = 0; i < this.cancellationPolicys.length; i++) {
				cancellationPolicysTableData.push({
					id: i,
					cancellationPolicyId: this.cancellationPolicys[i].cancellationPolicyId,
					cancellationPolicyId: this.cancellationPolicys[i].cancellationPolicyId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-cancellation-policys', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToHostDetail(id) {
	      this.$router.push({ name: 'HostDetail', params: { hostId: id.toString() }})
	    },
	    routingToGuestDetail(id) {
	      this.$router.push({ name: 'GuestDetail', params: { guestId: id.toString() }})
	    },
	    routingToListingDetail(id) {
	      this.$router.push({ name: 'ListingDetail', params: { listingId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToAmenityDetail(id) {
	      this.$router.push({ name: 'AmenityDetail', params: { amenityId: id.toString() }})
	    },
	    routingToListingAmenityDetail(id) {
	      this.$router.push({ name: 'ListingAmenityDetail', params: { listingAmenityId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToSupportTicketDetail(id) {
	      this.$router.push({ name: 'SupportTicketDetail', params: { supportTicketId: id.toString() }})
	    },
	    routingToTicketResponseDetail(id) {
	      this.$router.push({ name: 'TicketResponseDetail', params: { ticketResponseId: id.toString() }})
	    },
	    routingToFavoriteDetail(id) {
	      this.$router.push({ name: 'FavoriteDetail', params: { favoriteId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToCancellationPolicyDetail(id) {
	      this.$router.push({ name: 'CancellationPolicyDetail', params: { cancellationPolicyId: id.toString() }})
	    },
	    routingToTransactionDetail(id) {
	      this.$router.push({ name: 'TransactionDetail', params: { transactionId: id.toString() }})
	    },
	    routingToAdminDetail(id) {
	      this.$router.push({ name: 'AdminDetail', params: { adminId: id.toString() }})
	    },
	    routingToFeedbackDetail(id) {
	      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalCancellationPolicys = false;
	
	      const currentDate = new Date().getTime();
	      this.cancellationPolicyToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.cancellationPolicyToAdd);
	      console.log(jsonData);
	      
	      const res = await CancellationPolicyService.addCancellationPolicy(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderCancellationPolicysTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.cancellationPolicy-link {
	color: #11ba81;
}

</style>
