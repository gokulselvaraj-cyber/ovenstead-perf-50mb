export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Rule {
  id: string;
  note: string;
  amount: number;
  branchCode?: string;
  currency: string;
  channel: string;
  feeAmount?: number;
  ratePercent: number;
  region: string;
  dueDate?: string;
  reference: string;
  priority: number;
  effectiveDate?: string;
  expiryDate: string;
  status: string;
  approvedBy?: string;
  riskBand: string;
  accountId: string;
  active?: boolean;
  score: number;
  limitAmount: number;
  term?: number;
  customerId: string;
  createdAt: string;
  attempts?: number;
  updatedAt: string;
  externalId: string;
  productCode?: string;
  reasonCode: string;
}
