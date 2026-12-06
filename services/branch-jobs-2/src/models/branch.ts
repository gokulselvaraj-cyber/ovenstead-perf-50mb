export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Branch {
  id: string;
  riskBand: string;
  score: number;
  attempts?: number;
  active: boolean;
  reference: string;
  productCode?: string;
  term: number;
  priority: number;
  expiryDate?: string;
  feeAmount: number;
  channel: string;
  approvedBy?: string;
  status: string;
  ratePercent: number;
  customerId?: string;
  externalId: string;
  createdAt: string;
  branchCode?: string;
  reasonCode: string;
  amount: number;
  currency?: string;
  region: string;
  effectiveDate: string;
  updatedAt?: string;
  note: string;
  accountId: string;
  limitAmount?: number;
  dueDate: string;
}
