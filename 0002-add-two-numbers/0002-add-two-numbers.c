/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* addTwoNumbers(struct ListNode* l1, struct ListNode* l2) 
{
    int sum,carry=0;
  struct ListNode*head3=NULL;
  struct ListNode*temp3;
  struct ListNode*temp1=l1;
  struct ListNode*temp2=l2;
  while(temp1!=NULL||temp2!=NULL||carry>0)
  { 
    sum=carry;
     if(temp1)
     {
       sum+=temp1->val;
     }  
     if(temp2)
     {
      sum+=temp2->val;
     }
     carry=sum/10;
     sum=sum%10;
     if(head3==NULL)
     {
       head3=malloc(sizeof(struct ListNode));
       head3->val=sum;
       head3->next=NULL;
       temp3=head3;
     }
     else
     {
       temp3->next=malloc(sizeof(struct ListNode));
       temp3=temp3->next;
       temp3->val=sum;
       temp3->next=NULL;
     }
     if(temp1)
     {
      temp1=temp1->next;
     }
     if(temp2)
     {
      temp2=temp2->next;
     }
  } 
  return head3;
}