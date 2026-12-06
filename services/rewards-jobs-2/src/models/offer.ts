export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Offer {
  id: string;
  region: string;
  accountId: string;
  limitAmount?: number;
  amount: number;
  externalId: string;
  currency?: string;
  effectiveDate: string;
  expiryDate: string;
  productCode?: string;
  reasonCode: string;
  score: number;
  createdAt?: string;
  customerId: string;
  active: boolean;
  channel?: string;
  updatedAt: string;
  priority: number;
  branchCode?: string;
  approvedBy: string;
  riskBand: string;
  reference?: string;
  note: string;
  dueDate: string;
  feeAmount?: number;
  term: number;
  status: string;
  attempts?: number;
  ratePercent: number;
}
